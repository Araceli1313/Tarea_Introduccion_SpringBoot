package com.aasencio.conocimientoabiertoapi.controllers;

import com.aasencio.conocimientoabiertoapi.dto.TopProductDTO;
import com.aasencio.conocimientoabiertoapi.services.ReportsService;
import com.aasencio.conocimientoabiertoapi.services.SaleService;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/v1/reports")
@RequiredArgsConstructor
public class ReportsController {
    private final ReportsService reportsService;
    private final SaleService saleService;

    @GetMapping("/branch-sales")
    public ResponseEntity<?> branchSales(
            @RequestParam Long branch_id,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime start,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime end) {
        return ResponseEntity.ok(saleService.findByBranchBetween(branch_id, start, end));
    }

    @GetMapping("/top-products")
    public ResponseEntity<List<TopProductDTO>> topProducts(@RequestParam(defaultValue = "5") int limit) {
        return ResponseEntity.ok(reportsService.topProducts(limit));
    }
}
