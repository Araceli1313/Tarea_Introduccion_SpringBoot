package com.aasencio.conocimientoabiertoapi.repositories;

import com.aasencio.conocimientoabiertoapi.models.Sale;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface SaleRepository extends JpaRepository<Sale, Long> {
    List<Sale> findByBranchBranchId(Long branchId);
    List<Sale> findByBranchBranchIdAndDatetimeBetween(Long branchId, LocalDateTime start, LocalDateTime end);
    boolean existsByBranchBranchId(Long branchId);
}
