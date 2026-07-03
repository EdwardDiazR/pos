package com.cafeteria.pos.modules.business.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.SuperBuilder;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@MappedSuperclass
@Getter
@Setter
public abstract class BaseTenantEntity {

/*    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Long id;*/

    @Column(name = "tenant_id", nullable = false)
    private Long tenantId;

    /*@CreationTimestamp
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;*/
}
