package com.cafeteria.pos.modules.sales.repository;


import com.cafeteria.pos.modules.sales.entity.Sale;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface SaleRepository extends JpaRepository<Sale,Long> {

    @Query("UPDATE Sale s SET s.isDeleted = 1, s.status = 'CANCELLED' WHERE s.id = :saleId AND s.tenantId = :tenantId")
    void cancelOrder(Long saleId, String tenantId);

    @Query("""
       SELECT s
       FROM Sale s
       LEFT JOIN FETCH s.items
       WHERE s.id = :id AND s.tenantId = :tenantId
       """)
    Optional<Sale> findByIdWithItems(Long id, String tenantId);
}
