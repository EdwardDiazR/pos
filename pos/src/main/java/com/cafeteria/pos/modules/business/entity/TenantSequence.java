package com.cafeteria.pos.modules.business.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(
        name = "TENANT_SEQUENCES",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "UK_TENANT_SEQUENCE",
                        columnNames = {"tenant_id", "sequence_name"}
                )
        }
)
@Getter
@Setter
public class TenantSequence {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID")
    private Long id;

    @Column(name = "TENANT_ID", nullable = false)
    private Long tenantId;

    @Column(name = "SEQUENCE_NAME", nullable = false, length = 50)
    private String sequenceName;

    @Column(name = "CURRENT_VALUE", nullable = false)
    private Long currentValue;

    @Column(name = "PREFIX", length = 10)
    private String prefix;
}