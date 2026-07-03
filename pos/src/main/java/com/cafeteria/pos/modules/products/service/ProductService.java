package com.cafeteria.pos.modules.products.service;

import com.cafeteria.pos.exceptions.ValidationException;
import com.cafeteria.pos.modules.business.TenantContext;
import com.cafeteria.pos.modules.business.entity.TenantSequence;
import com.cafeteria.pos.modules.business.service.TenantSequenceService;
import com.cafeteria.pos.modules.categories.entity.Category;
import com.cafeteria.pos.modules.products.DTOs.request.CreateProductRequest;
import com.cafeteria.pos.modules.products.entity.Product;
import com.cafeteria.pos.modules.products.entity.PricingResult;
import com.cafeteria.pos.modules.products.repository.ProductRepository;
import jakarta.annotation.Nullable;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.ILoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.Set;

@Service
public class ProductService {

    private final ProductPricingService _pricingService;
    private final TenantSequenceService _sequenceService;

    private final ProductRepository repository;

    private static final BigDecimal ONE_HUNDRED = new BigDecimal(100);
    private final Long TENANT_ID = 1L;

    private String tenantId;

    public ProductService(ProductPricingService pricingService, TenantSequenceService sequenceService, ProductRepository repository) {

        _pricingService = pricingService;
        _sequenceService = sequenceService;
        this.repository = repository;
    }

    public List<Product> getAllProducts() {

        List<Product> products = repository.getByTenantId(TenantContext.getTenantId());
        return products;
    }

    public List<Product> searchProduct(@Nullable String name,
                                       @Nullable String sku,
                                       @Nullable String barcode,
                                       @Nullable Long skuNumber) {

        //TODO: Get tenantId from JWT OR Context


        if (barcode != null) {
            return repository.searchProducts(barcode, TENANT_ID);
        }

        if (skuNumber != null) {
            return repository.getBySkuNumberAndTenantId(skuNumber, TENANT_ID);

        }

        if (sku != null) {
            return repository.searchProducts(sku, TENANT_ID);
        }

        if (name != null) {
            return repository.searchProducts(name, TENANT_ID);

        }


        throw new IllegalArgumentException(
                "Debe enviar sku, nombre o codigo de barras"
        );

    }

    public Product getProductById(Long productId) {
        return repository.getByIdAndTenantId(productId, TENANT_ID)
                .orElseThrow(() -> new RuntimeException("Product not found"));
    }

    public Product getProductBySku(String sku) {
        return repository.getBySkuAndTenantId(sku, TENANT_ID)
                .orElseThrow(() -> new RuntimeException("Product not found"));
    }

    public Product getProductByBarcode(String barcode) {
        return repository.getByBarcodeAndTenantId(barcode, TENANT_ID)
                .orElseThrow(() -> new RuntimeException("Product not found"));
    }

    private List<Product> getProductsByName(String name) {
        return repository.findByNameContainingIgnoreCaseAndTenantId(name, TENANT_ID);
    }

    public void getProductsByCategories(Set<String> categories) {}

    public Product createProduct(CreateProductRequest productRequest) throws Exception {

        System.out.println(tenantId);
        validateProduct(productRequest);

        PricingResult productPricing = _pricingService.calculateProductPricing(
                productRequest.cost(),
                productRequest.price(),
                productRequest.marginRate(),
                productRequest.taxRate());

        BigDecimal cost = productRequest.cost();
        BigDecimal finalMarginRate = productPricing.marginRate();
        BigDecimal marginAmount = productPricing.marginAmount();
        BigDecimal salePriceBeforeTax = productPricing.salePrice();
        BigDecimal taxRate = productPricing.taxRate();
        BigDecimal taxAmount = productPricing.taxAmount();
        BigDecimal salePriceFinal = productPricing.salePrice().add(taxAmount);

        //todo: validate TenantId, UserId, Role and permission

        Long TENANT_ID =  TenantContext.getTenantId();
        TenantSequence sequence = _sequenceService.getSequence(TENANT_ID, "PRODUCT");
        Long skuNumber = _sequenceService.next(sequence);
        String sku = _sequenceService.format(sequence.getSequenceName(), skuNumber, sequence.getPrefix());

        Product product = new Product();
        product.setTenantId(TENANT_ID);//GET TenantId from JWT
        product.setName(productRequest.name().toUpperCase());
        product.setCostPrice(cost);
        product.setMarginRate(finalMarginRate);
        product.setMarginAmount(marginAmount);
        product.setSalePriceBeforeTax(salePriceBeforeTax);
        product.setSalePriceFinal(salePriceFinal);
        product.setCategories(productRequest.categories());
        product.setTaxRate(taxRate);
        product.setDiscountRate(BigDecimal.ZERO);
        product.setSku(sku);
        product.setSkuNumber(skuNumber);
        product.setBarcode(productRequest.barcode());
        product.setCreatedAt(LocalDateTime.now());
        product.setIsActive(true);

        repository.save(product);

        return product;
    }

    public void updateProduct(Long id, Object request) {}

    void deleteProduct(Long id) {}

    void activateProduct(Long id) {
        Product product = repository.getReferenceById(id);
        product.setIsActive(true);
        repository.save(product);
    };

    void deactivateProduct(Long id) {
        Product product = repository.getReferenceById(id);
        product.setIsActive(false);
        repository.save(product);
    };

    public void changePrice(Long productId, BigDecimal newPrice) {
        Product product = repository.getReferenceById(productId);

//      PricingResult pricingResult =  _pricingService.changePrice(product.getId(),product.getCostPrice(),product.getMarginRate(),newPrice,product.getTaxRate());
    }

    public void validateProduct(CreateProductRequest request) {
        final BigDecimal cost = request.cost();

        final boolean hasPrice = request.price() != null;
        final boolean hasMargin = request.marginRate() != null;
        final boolean hasTaxRate = request.taxRate() != null;

        String barcode = request.barcode();

        if (barcode != null) {
            barcode = barcode.trim().toUpperCase();
            if (barcode.isEmpty()) {
                barcode = null;
            }
        }

        boolean existsByNameAndTenantId = repository.existsByNameAndTenantId(request.name(), TENANT_ID);
        boolean existsBySkuAndTenantId = repository.existsBySkuAndTenantId(request.sku(), TENANT_ID);
        boolean existsByBarcodeAndTenantId = barcode != null && repository.existsByBarcodeAndTenantId(barcode, TENANT_ID);

        if (existsByNameAndTenantId) {
            throw new IllegalArgumentException("Ya existe un producto con este nombre");
        }

        if (existsByBarcodeAndTenantId) {
            throw new IllegalArgumentException("Ya existe un producto con este Codigo de barras");
        }

        if (existsBySkuAndTenantId) {
            throw new IllegalArgumentException("Ya existe un producto con este SKU");
        }

        if (request.cost() == null) {
            throw new IllegalArgumentException("El costo es requerido");
        }

        if (cost.compareTo(BigDecimal.ZERO) <= 0) {
            throw new ValidationException("El costo debe ser mayor a cero");
        }

        if (request.name() == null || request.name().isBlank()) {
            throw new IllegalArgumentException("El nombre es requerido");
        }

        if (hasPrice && hasMargin) {
            throw new IllegalArgumentException("Debe enviar precio o margen, pero no ambos");
        }

        if (!hasPrice && !hasMargin) {
            throw new IllegalArgumentException("Precio o margen, es requerido");
        }
        if (hasMargin && request.marginRate().compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException(
                    "El margen de ganancia no puede ser negativo"
            );
        }

        if (hasTaxRate && request.taxRate().compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException(
                    "El impuesto no puede ser negativo"
            );
        }

    }

}
