package com.cafeteria.pos.modules.products.DTOs.request;

import com.cafeteria.pos.modules.categories.entity.Category;
import jakarta.annotation.Nonnull;
import jakarta.annotation.Nullable;

import java.math.BigDecimal;
import java.util.List;
import java.util.Set;

public record CreateProductRequest(String name,
                                  @Nonnull BigDecimal cost,
                                   @Nullable BigDecimal marginRate,
                                   @Nullable BigDecimal price,
                                   String sku,
                                   @Nullable String barcode,
                                   BigDecimal taxRate,
                                   @Nullable  List<Category> categories) {
}
