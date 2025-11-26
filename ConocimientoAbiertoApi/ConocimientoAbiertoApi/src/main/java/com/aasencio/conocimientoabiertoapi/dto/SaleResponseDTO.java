package com.aasencio.conocimientoabiertoapi.dto;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class SaleResponseDTO {
    private Long saleId;
    private LocalDateTime datetime;
    private Long branchId;
    private BigDecimal total;
    private List<SaleDetailResponse> details;

    @Data
    public static class SaleDetailResponse {
        private Long productId;
        private String productName;
        private Integer quantity;
        private BigDecimal unitPrice;
        private BigDecimal subtotal;
    }
}
