package com.aasencio.conocimientoabiertoapi.services;

import com.aasencio.conocimientoabiertoapi.dto.TopProductDTO;
import com.aasencio.conocimientoabiertoapi.repositories.SaleDetailRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ReportsService {
    private final SaleDetailRepository saleDetailRepository;

    public List<TopProductDTO> topProducts(int limit) {
        List<Object[]> rows = saleDetailRepository.findTopProducts(PageRequest.of(0, limit));
        return rows.stream().map(r -> new TopProductDTO(
                ((Number) r[0]).longValue(),
                (String) r[1],
                ((Number) r[2]).longValue()
        )).collect(Collectors.toList());
    }
}
