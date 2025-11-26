package com.aasencio.conocimientoabiertoapi.repositories;

import com.aasencio.conocimientoabiertoapi.models.Branch;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface BranchRepository extends JpaRepository<Branch, Long> {
    boolean existsByBranchCode(String branchCode);
    Optional<Branch> findByBranchCode(String branchCode);
}
