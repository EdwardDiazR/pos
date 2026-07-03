package com.cafeteria.pos.modules.products.controller;

import com.cafeteria.pos.modules.products.DTOs.request.CreateProductRequest;
import com.cafeteria.pos.modules.products.DTOs.response.CreateProductResponseDTO;
import com.cafeteria.pos.modules.products.entity.Product;
import com.cafeteria.pos.modules.products.service.ProductService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Locale;

@RestController
@RequestMapping("api/v1/products")
public class ProductController {

    private final ProductService _productService;

    public ProductController(ProductService productService) {
        this._productService = productService;
    }

    @GetMapping("search")
    public ResponseEntity<?> searchProduct(@RequestParam(value = "sku", required = false) String sku,
                                           @RequestParam(value = "skuNumber", required = false) Long skuNumber,
                                           @RequestParam(value = "name", required = false) String name,
                                           @RequestParam(value = "barcode", required = false) String barcode) {

        long start = System.currentTimeMillis();

        try {

            List<Product> productsSearchResult = _productService.searchProduct(name, sku, barcode, skuNumber);

            return ResponseEntity.ok(productsSearchResult);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        } finally {
            long end = System.currentTimeMillis();
            String msj = String.format("Search tomó %s ms", (end - start));
            System.out.println(msj);
        }
    }

    @GetMapping("{id}")
    public ResponseEntity<?> getProductById(@PathVariable("id") Long id) {
        try {
            return ResponseEntity.ok(_productService.getProductById(id));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }



    @GetMapping("/barcode/{barcode}")
    public ResponseEntity<?> getProductByBarcode(@PathVariable("barcode") String barcode) {
        try {
            return ResponseEntity.ok(_productService.getProductByBarcode(barcode));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PostMapping
    public ResponseEntity<?> createProduct(
            @RequestBody CreateProductRequest createProductRequest) {

        String formatedDate = LocalDateTime.now()
                .format(DateTimeFormatter
                        .ofPattern("dd/MM/yyyy hh:mm a", Locale.of("es", "DO")));
        try {
            Product product = _productService.createProduct(createProductRequest);
            CreateProductResponseDTO response = new CreateProductResponseDTO(product,
                    "Producto creado exitosamente",
                    200,
                    formatedDate);

            return ResponseEntity.ok(response);
        } catch (Exception e) {

            CreateProductResponseDTO response = new CreateProductResponseDTO(null,
                    e.getMessage(),
                    400,
                    formatedDate);

            return ResponseEntity.status(response.statusCode()).body(response);
        }
    }

    @GetMapping()
    public ResponseEntity<?> getAllProductsByTenantId() {
        try {
            return ResponseEntity.ok(_productService.getAllProducts());
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

}
