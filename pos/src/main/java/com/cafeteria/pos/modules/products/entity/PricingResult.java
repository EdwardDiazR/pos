package com.cafeteria.pos.modules.products.entity;

import java.math.BigDecimal;

public record PricingResult(        BigDecimal costPrice,
                                    BigDecimal salePrice,
                                    BigDecimal marginAmount,
                                    BigDecimal marginRate,
                                    BigDecimal taxRate,
                                    BigDecimal taxAmount,
                                    BigDecimal finalPrice) {

}
