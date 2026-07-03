package com.cafeteria.pos.modules.sales.entity;

import com.cafeteria.pos.modules.business.entity.BaseTenantEntity;
import com.cafeteria.pos.modules.sales.enums.PaymentStatus;
import com.cafeteria.pos.modules.sales.enums.SaleStatus;
import com.cafeteria.pos.modules.users.entity.User;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;
import org.springframework.beans.factory.annotation.Value;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.util.List;

@Entity
@Table(name = "SALES")
@Getter
@Setter
public class Sale extends BaseTenantEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sale_seq")
    @SequenceGenerator(
            name = "sale_seq",
            sequenceName = "SALE_SEQ",
            allocationSize = 1
    )
    private Long id;

    @Column(name = "created_at")
    private Instant createdAt;

    @Enumerated(EnumType.STRING)
    private SaleStatus status;

//    @ManyToOne(fetch = FetchType.LAZY)
//    @JoinColumn(name = "user_id")
//    private User user;

    @OneToMany(mappedBy = "sale",
            cascade = CascadeType.ALL,
            orphanRemoval = true)
    private List<SaleItem> items;

    @Column(name = "subtotal")
    private BigDecimal subTotal;

    @Column(name = "discount")
    private BigDecimal discount;

    @Column(name = "tax")
    private BigDecimal tax;

    @Column(name = "total")
    private BigDecimal total;

    @Column(name = "payment_method")
    private String paymentMethod;

    @Enumerated(EnumType.STRING)
    @Column(name = "payment_status")
    private PaymentStatus paymentStatus;

    @Column(name = "is_deleted")
    private Boolean isDeleted;

/*    @Column(name = "created_by")
    private User createdBy;*/

    @PrePersist
    public void prePersist() {

        this.isDeleted = false;
    }
}