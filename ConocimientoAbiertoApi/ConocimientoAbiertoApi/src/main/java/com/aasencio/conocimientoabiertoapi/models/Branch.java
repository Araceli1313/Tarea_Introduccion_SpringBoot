package com.aasencio.conocimientoabiertoapi.models;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "branches", uniqueConstraints = {@UniqueConstraint(columnNames = "branch_code")})
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @ToString
public class Branch {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long branchId;

    private String name;
    private String address;
    private String phone;

    @Column(name = "branch_code", nullable = false, unique = true)
    private String branchCode;

    @OneToMany(mappedBy = "branch", cascade = CascadeType.ALL)
    private List<Sale> sales;
}
