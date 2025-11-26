package com.aasencio.conocimientoabiertoapi.models;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.util.List;

@Entity
@Table(name = "products", uniqueConstraints = {@UniqueConstraint(columnNames = "barcode")})
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @ToString
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long productId;

    private String name;
    private String category;

    @Column(precision = 12, scale = 2)
    private BigDecimal price;

    @Column(nullable = false, unique = true)
    private String barcode;

    @OneToMany(mappedBy = "product")
    private List<SaleDetail> saleDetails;
}
