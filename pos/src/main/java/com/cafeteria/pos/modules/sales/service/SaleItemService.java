package com.cafeteria.pos.modules.sales.service;

import com.cafeteria.pos.modules.products.entity.Product;
import com.cafeteria.pos.modules.products.service.ProductService;
import com.cafeteria.pos.modules.sales.DTOs.CreateSaleItemRequest;
import com.cafeteria.pos.modules.sales.entity.Sale;
import com.cafeteria.pos.modules.sales.entity.SaleItem;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.UUID;

@Service
public class SaleItemService {
    private static final int SCALE = 2;
    private static final RoundingMode ROUNDING = RoundingMode.HALF_UP;

    private ProductService productService;

    public SaleItemService(ProductService productService){
        this.productService = productService;
    }

    public SaleItem createSaleItem(CreateSaleItemRequest saleItemRequest) {
        Product product =productService.getProductById(saleItemRequest.productId()); //todo: call db or cache to get product

        BigDecimal discountRate = product.getDiscountRate() != null ? product.getDiscountRate() : BigDecimal.ZERO;
        BigDecimal taxRate = product.getTaxRate() != null ? product.getTaxRate() : BigDecimal.ZERO;

        BigDecimal subtotal = calculateSubtotal(product.getSalePriceBeforeTax(), saleItemRequest.quantity());
        BigDecimal discountAmount = calculateDiscount(subtotal,discountRate);
        BigDecimal taxAmount = calculateTax(subtotal,discountAmount,taxRate);
        BigDecimal total = subtotal.subtract(discountAmount).add(taxAmount);

        return SaleItem.builder()
                .productName(product.getName())
                .product(product)
                .quantity(saleItemRequest.quantity())
                .price(product.getSalePriceBeforeTax())
                .taxRate(product.getTaxRate())
                .taxAmount(taxAmount)
                .discountRate(discountRate)
                .discountAmount(discountAmount)
                .subtotal(subtotal)
                .total(total)
                .build();
    }

    private BigDecimal calculateSubtotal(BigDecimal price,Integer quantity) {
        return price
                .multiply(BigDecimal.valueOf(quantity))
                .setScale(SCALE, ROUNDING);
    }

    private BigDecimal calculateDiscount(BigDecimal subtotal, BigDecimal discountRate) {
        return subtotal.multiply(discountRate).setScale(SCALE, ROUNDING);
    }

    private BigDecimal calculateTax(BigDecimal subtotal, BigDecimal discountAmount, BigDecimal taxRate) {
        BigDecimal netAmount = subtotal.subtract(discountAmount);
        return netAmount.multiply(taxRate).setScale(SCALE, ROUNDING);
    }


}
