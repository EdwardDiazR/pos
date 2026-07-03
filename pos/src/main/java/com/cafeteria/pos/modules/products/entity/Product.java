package com.cafeteria.pos.modules.products.entity;

import com.cafeteria.pos.modules.business.entity.BaseTenantEntity;
import com.cafeteria.pos.modules.categories.entity.Category;
import jakarta.annotation.Nullable;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "PRODUCTS")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Product extends BaseTenantEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "product_seq")
    @SequenceGenerator(
            name = "product_seq",
            sequenceName = "PRODUCT_SEQ",
            allocationSize = 1
    )
    private Long id;

    @Column(name = "name", nullable = false, length = 150)
    private String name;

    @Column(name = "sku", nullable = false,length = 30)
    private String sku;

    @Column(name = "sku_number", nullable = false,length = 30)
    private Long skuNumber;

    @Nullable
    @Column(name = "barcode",nullable = true)
    private String barcode;

    @Column(name = "cost_price", nullable = false)
    private BigDecimal costPrice;

    @Column(name = "margin_rate")
    private BigDecimal marginRate;

    @Column(name = "margin_amount")
    private BigDecimal marginAmount;

    @Column(name = "sale_price_before_tax")
    private BigDecimal salePriceBeforeTax;

    @Column(name = "sale_price_final")
    private BigDecimal salePriceFinal;

    @Column(name = "tax_rate")
    private BigDecimal taxRate;

    @Column(name = "discount_rate")
    private BigDecimal discountRate;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
            name = "PRODUCT_CATEGORIES",
            joinColumns = @JoinColumn(name = "product_id"),
            inverseJoinColumns = @JoinColumn(name = "category_id")
    )
    private List<Category> categories;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @Column(name = "is_active",nullable = false)
    private Boolean isActive;
}