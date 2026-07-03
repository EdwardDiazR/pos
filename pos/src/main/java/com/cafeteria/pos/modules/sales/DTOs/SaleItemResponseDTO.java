package com.cafeteria.pos.modules.sales.DTOs;

import java.math.BigDecimal;

public record SaleItemResponseDTO(
        String producto,
        Integer cantidad,
        BigDecimal precioUnitario,
        BigDecimal subtotal,
        BigDecimal impuesto,
        BigDecimal total
) {
}