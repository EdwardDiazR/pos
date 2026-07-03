package com.cafeteria.pos.modules.sales.DTOs;

public record CancelOrderRequest(Long saleId,
                                 String reason,
                                 Long userId) {
}
