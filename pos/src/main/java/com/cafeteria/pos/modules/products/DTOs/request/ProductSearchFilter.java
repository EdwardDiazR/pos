package com.cafeteria.pos.modules.products.DTOs.request;

import java.math.BigDecimal;

public record ProductSearchFilter(String name,
                                  String barcode,
                                  String sku,
                                  Long categoryId,
                                  Boolean isActive,
                                  BigDecimal minPrice,
                                  BigDecimal maxPrice) {
}
