package com.cafeteria.pos.modules.sales.DTOs;

import java.util.List;


public record CreateSaleRequest(Integer userId,
                                String paymentMethod,
                                Boolean isPaid,
                                List<CreateSaleItemRequest> items
                                ) { }
