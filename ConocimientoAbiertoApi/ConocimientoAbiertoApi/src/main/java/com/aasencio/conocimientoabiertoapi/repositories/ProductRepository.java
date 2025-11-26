package com.aasencio.conocimientoabiertoapi.repositories;

import com.aasencio.conocimientoabiertoapi.models.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ProductRepository extends JpaRepository<Product, Long> {
    boolean existsByBarcode(String barcode);
    Optional<Product> findByBarcode(String barcode);
    List<Product> findByCategory(String category);
}
