package com.cafeteria.pos.modules.sales.controller;

import com.cafeteria.pos.modules.products.entity.Product;
import com.cafeteria.pos.modules.sales.DTOs.CancelOrderRequest;
import com.cafeteria.pos.modules.sales.DTOs.CreateSaleRequest;
import com.cafeteria.pos.modules.sales.DTOs.SaleResponseDTO;
import com.cafeteria.pos.modules.sales.entity.Sale;
import com.cafeteria.pos.modules.sales.service.SaleService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/v1/sale")
public class SalesController {

    private final SaleService _saleService;

    public SalesController(SaleService saleService) {
        this._saleService = saleService;
    }

    @PostMapping()
    public ResponseEntity<?> createSale(@RequestBody CreateSaleRequest createSaleRequest) {
        try {
            SaleResponseDTO sale = _saleService.createSale(createSaleRequest);
            return ResponseEntity.ok(sale);

        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

  @GetMapping("{id}")
    public ResponseEntity<?> getSaleById(@PathVariable Long id) {
       SaleResponseDTO sale = _saleService.getSaleById(id);
        return ResponseEntity.ok(sale);
    }

 /*   @GetMapping("{id}")
    public ResponseEntity<?> getSaleByUserId(@RequestParam Long userId) {
        return ResponseEntity.ok(_saleService.getSalesByUserId(userId));
    }*/



    @DeleteMapping("{id}")
    public ResponseEntity<?> deleteOrder(@RequestBody CancelOrderRequest cancelOrderRequest) {
        return ResponseEntity.ok(_saleService.cancelSale(cancelOrderRequest));
    }
}
