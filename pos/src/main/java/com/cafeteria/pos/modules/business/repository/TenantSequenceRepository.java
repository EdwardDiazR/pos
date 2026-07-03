package com.cafeteria.pos.modules.business.repository;

import com.cafeteria.pos.modules.business.entity.TenantSequence;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface TenantSequenceRepository extends JpaRepository<TenantSequence, Long> {

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("""
    SELECT t FROM TenantSequence t
    WHERE t.tenantId = :tenantId
    AND t.sequenceName = :name
""")
    Optional<TenantSequence> findForUpdate(
            @Param("tenantId") Long tenantId,
            @Param("name") String name
    );
}
