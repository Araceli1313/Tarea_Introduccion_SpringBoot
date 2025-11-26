package com.aasencio.conocimientoabiertoapi.services;

import com.aasencio.conocimientoabiertoapi.dto.*;
import com.aasencio.conocimientoabiertoapi.models.*;
import com.aasencio.conocimientoabiertoapi.repositories.*;
import com.aasencio.conocimientoabiertoapi.exceptions.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import org.springframework.data.domain.PageRequest;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class SaleService {
    private final SaleRepository saleRepository;
    private final BranchRepository branchRepository;
    private final ProductRepository productRepository;
    private final SaleDetailRepository saleDetailRepository;

    @Transactional
    public SaleResponseDTO createSale(SaleRequestDTO request) {
        Branch branch = branchRepository.findById(request.getBranchId())
                .orElseThrow(() -> new NotFoundException("Sucursal no encontrada"));

        Sale sale = new Sale();
        sale.setBranch(branch);
        sale.setDatetime(LocalDateTime.now());

        List<SaleDetail> details = new ArrayList<>();
        BigDecimal total = BigDecimal.ZERO;

        for (SaleRequestDTO.SaleDetailRequest d : request.getDetails()) {
            Product p = productRepository.findById(d.getProductId())
                    .orElseThrow(() -> new NotFoundException("Producto no encontrado: " + d.getProductId()));
            BigDecimal unitPrice = p.getPrice();
            BigDecimal qty = BigDecimal.valueOf(d.getQuantity());
            BigDecimal subtotal = unitPrice.multiply(qty);
            SaleDetail sd = new SaleDetail();
            sd.setSale(sale);
            sd.setProduct(p);
            sd.setQuantity(d.getQuantity());
            sd.setUnitPrice(unitPrice);
            sd.setSubtotal(subtotal);
            details.add(sd);
            total = total.add(subtotal);
        }

        sale.setDetails(details);
        sale.setTotal(total);
        Sale saved = saleRepository.save(sale);

        SaleResponseDTO response = new SaleResponseDTO();
        response.setSaleId(saved.getSaleId());
        response.setDatetime(saved.getDatetime());
        response.setBranchId(saved.getBranch().getBranchId());
        response.setTotal(saved.getTotal());
        List<SaleResponseDTO.SaleDetailResponse> list = saved.getDetails().stream().map(sd -> {
            SaleResponseDTO.SaleDetailResponse r = new SaleResponseDTO.SaleDetailResponse();
            r.setProductId(sd.getProduct().getProductId());
            r.setProductName(sd.getProduct().getName());
            r.setQuantity(sd.getQuantity());
            r.setUnitPrice(sd.getUnitPrice());
            r.setSubtotal(sd.getSubtotal());
            return r;
        }).collect(Collectors.toList());
        response.setDetails(list);
        return response;
    }

    public List<SaleResponseDTO> listAll() {
        return saleRepository.findAll().stream().map(this::toResponse).collect(Collectors.toList());
    }

    public SaleResponseDTO findById(Long id) {
        Sale s = saleRepository.findById(id).orElseThrow(() -> new NotFoundException("Venta no encontrada"));
        return toResponse(s);
    }

    public List<SaleResponseDTO> findByBranch(Long branchId) {
        return saleRepository.findByBranchBranchId(branchId).stream().map(this::toResponse).collect(Collectors.toList());
    }

    public List<SaleResponseDTO> findByBranchBetween(Long branchId, LocalDateTime start, LocalDateTime end) {
        return saleRepository.findByBranchBranchIdAndDatetimeBetween(branchId, start, end).stream().map(this::toResponse).collect(Collectors.toList());
    }

    private SaleResponseDTO toResponse(Sale s) {
        SaleResponseDTO r = new SaleResponseDTO();
        r.setSaleId(s.getSaleId());
        r.setDatetime(s.getDatetime());
        r.setBranchId(s.getBranch().getBranchId());
        r.setTotal(s.getTotal());
        List<SaleResponseDTO.SaleDetailResponse> list = s.getDetails().stream().map(sd -> {
            SaleResponseDTO.SaleDetailResponse rr = new SaleResponseDTO.SaleDetailResponse();
            rr.setProductId(sd.getProduct().getProductId());
            rr.setProductName(sd.getProduct().getName());
            rr.setQuantity(sd.getQuantity());
            rr.setUnitPrice(sd.getUnitPrice());
            rr.setSubtotal(sd.getSubtotal());
            return rr;
        }).collect(Collectors.toList());
        r.setDetails(list);
        return r;
    }
}
