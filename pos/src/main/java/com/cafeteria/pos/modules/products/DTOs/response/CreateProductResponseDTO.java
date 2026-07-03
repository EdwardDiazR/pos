package com.cafeteria.pos.modules.products.DTOs.response;

import com.cafeteria.pos.modules.products.entity.Product;

public record CreateProductResponseDTO(
        Product data,
        String message,
        Integer statusCode,
        String date
) {
}
