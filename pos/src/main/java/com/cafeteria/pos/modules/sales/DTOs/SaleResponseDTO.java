package com.cafeteria.pos.modules.sales.DTOs;

import java.math.BigDecimal;
import java.util.List;

public record SaleResponseDTO(
        Long id,
        String estado,
        String metodoPago,
        String fecha,
        List<SaleItemResponseDTO> items,
        BigDecimal subtotal,
        BigDecimal descuento,
        BigDecimal impuesto,
        BigDecimal total

) {
}
