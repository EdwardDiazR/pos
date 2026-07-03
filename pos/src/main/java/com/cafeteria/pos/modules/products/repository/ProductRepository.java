
package com.cafeteria.pos.modules.products.repository;

import com.cafeteria.pos.modules.products.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface ProductRepository extends JpaRepository<Product, Long>,
        JpaSpecificationExecutor<Product> {

    Optional<Product> getByIdAndTenantId(Long id, Long tenantId);
    List<Product> getByTenantId(Long tenantId);

    Optional<Product> getBySkuAndTenantId(String sku, Long tenantId);

    Optional<Product> getByBarcodeAndTenantId(String barcode, Long tenantId);

    List<Product> getBySkuNumberAndTenantId(Long skuNumber, Long tenantId);

    List<Product> findByNameContainingIgnoreCaseAndTenantId(String name, Long tenantId);

    @Query("""
            SELECT p
            FROM Product p
            WHERE p.tenantId = :tenantId
            AND (
                UPPER(p.name) LIKE UPPER(CONCAT('%', :search, '%'))
                OR UPPER(p.sku) = UPPER(:search)
                OR (UPPER(p.barcode) = UPPER(:search) AND p.barcode IS NOT NULL)
            )
            """)
    List<Product> searchProducts(
            @Param("search") String search,
            @Param("tenantId") Long tenantId
    );

    boolean existsByNameAndTenantId(String name, Long tenantId
    );

    boolean existsBySkuAndTenantId(String sku, Long tenantId
    );
    boolean existsByBarcodeAndTenantId(String barcode, Long tenantId
    );


}