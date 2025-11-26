package com.aasencio.conocimientoabiertoapi.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

import java.util.List;

@Data
public class SaleRequestDTO {
    @NotNull
    private Long branchId;

    @NotEmpty
    private List<SaleDetailRequest> details;

    @Data
    public static class SaleDetailRequest {
        @NotNull
        private Long productId;

        @NotNull
        @Min(1)
        private Integer quantity;
    }
}
