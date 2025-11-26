package com.aasencio.conocimientoabiertoapi.controllers;

import com.aasencio.conocimientoabiertoapi.dto.SaleRequestDTO;
import com.aasencio.conocimientoabiertoapi.dto.SaleResponseDTO;
import com.aasencio.conocimientoabiertoapi.services.SaleService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/v1/sales")
@RequiredArgsConstructor
public class SaleController {
    private final SaleService saleService;

    @PostMapping
    public ResponseEntity<SaleResponseDTO> create(@Valid @RequestBody SaleRequestDTO dto) {
        SaleResponseDTO created = saleService.createSale(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping
    public ResponseEntity<List<SaleResponseDTO>> list() {
        return ResponseEntity.ok(saleService.listAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<SaleResponseDTO> get(@PathVariable Long id) {
        return ResponseEntity.ok(saleService.findById(id));
    }

    @GetMapping("/branch/{branchId}")
    public ResponseEntity<List<SaleResponseDTO>> byBranch(@PathVariable Long branchId) {
        return ResponseEntity.ok(saleService.findByBranch(branchId));
    }
}
