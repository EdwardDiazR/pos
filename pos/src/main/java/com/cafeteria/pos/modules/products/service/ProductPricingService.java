package com.cafeteria.pos.modules.products.service;

import com.cafeteria.pos.modules.products.entity.PricingResult;
import jakarta.annotation.Nullable;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;

@Service
public class ProductPricingService {

    private static final BigDecimal ONE_HUNDRED = new BigDecimal(100);

    public BigDecimal calculateMarginRate(BigDecimal cost, BigDecimal price) {
        return (price.subtract(cost)).divide(cost, 4, RoundingMode.HALF_UP);
    }

    public BigDecimal calculatePrice(BigDecimal cost,
                                     BigDecimal marginBenefitRate) {

        final BigDecimal marginRate = marginBenefitRate
                .divide(ONE_HUNDRED, 4, RoundingMode.HALF_UP);

        /*Formula precio = Costo + (Costo x Margen de ganancia % )*/
        return cost.add(cost.multiply(marginRate)).setScale(2, RoundingMode.HALF_UP);
    }

    public PricingResult calculateProductPricing(
            BigDecimal cost,
            @Nullable BigDecimal price,
            @Nullable BigDecimal marginRate,
            @Nullable BigDecimal taxRate
    ) {

        boolean hasPrice = price != null;
        boolean hasMarginRate = marginRate != null;

        if (hasPrice == hasMarginRate) {
            throw new IllegalArgumentException(
                    "Debe enviar precio o margen, pero no ambos."
            );
        }

        if (hasPrice) {
            return fromCostAndPrice(cost, price, taxRate);
        }

        return fromCostAndMargin(cost, marginRate, taxRate);
    }

    private PricingResult fromCostAndPrice(
            BigDecimal costPrice,
            BigDecimal salePrice,
            BigDecimal taxRate
    ) {

        final boolean hasTaxRate = taxRate != null;

        BigDecimal finalTaxRate = hasTaxRate ? taxRate.divide(ONE_HUNDRED, 4, RoundingMode.HALF_UP) : BigDecimal.ZERO;
        BigDecimal marginAmount = salePrice.subtract(costPrice);
        BigDecimal marginRate = calculateMarginRate(costPrice, salePrice);
        BigDecimal taxAmount = salePrice.multiply(finalTaxRate).setScale(2, RoundingMode.HALF_UP);
        BigDecimal finalPrice = salePrice.add(taxAmount).setScale(2, RoundingMode.HALF_UP);

        return new PricingResult(
                costPrice,
                salePrice,
                marginAmount,
                marginRate,
                finalTaxRate,
                taxAmount,
                finalPrice
        );
    }

    private PricingResult fromCostAndMargin(
            BigDecimal costPrice,
            BigDecimal marginRate,
            BigDecimal taxRate
    ) {

        final boolean hasTaxRate = taxRate != null;

        BigDecimal finalMarginRate = marginRate
                .divide(ONE_HUNDRED, 4, RoundingMode.HALF_UP);

        BigDecimal salePrice = calculatePrice(costPrice, marginRate);
        BigDecimal marginAmount = salePrice.subtract(costPrice);
        BigDecimal finalTaxRate = hasTaxRate ? taxRate.divide(ONE_HUNDRED, 4, RoundingMode.HALF_UP) : BigDecimal.ZERO;
        BigDecimal taxAmount = salePrice.multiply(finalTaxRate).setScale(2, RoundingMode.HALF_UP);
        BigDecimal finalPrice = salePrice.add(taxAmount).setScale(2, RoundingMode.HALF_UP);

        return new PricingResult(
                costPrice,
                salePrice,
                marginAmount,
                finalMarginRate,
                finalTaxRate,
                taxAmount,
                finalPrice
        );
    }


    public void changePrice(Long productId,
                            BigDecimal newCost,
                            @Nullable BigDecimal marginRate,
                            @Nullable BigDecimal newPrice,
                            @Nullable BigDecimal taxRate) {

        PricingResult result = calculateProductPricing(newCost,newPrice,marginRate,taxRate);

        //Search db for product Id, then update the database, and then add to product pricing history
    }

    public void changeTaxRateByProductId(Long productId){}
    public void applyDiscountFromRate(Long productId, BigDecimal discountRate){}
    public void applyDiscountFromAmount(Long productId, BigDecimal discountAmount){}

}
