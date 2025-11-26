package com.aasencio.conocimientoabiertoapi.repositories;

import com.aasencio.conocimientoabiertoapi.models.SaleDetail;
import com.aasencio.conocimientoabiertoapi.models.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface SaleDetailRepository extends JpaRepository<SaleDetail, Long> {
    boolean existsByProduct(Product product);

    @Query("SELECT sd.product.productId, sd.product.name, SUM(sd.quantity) FROM SaleDetail sd GROUP BY sd.product.productId, sd.product.name ORDER BY SUM(sd.quantity) DESC")
    List<Object[]> findTopProducts(Pageable pageable);
}
