package com.aasencio.conocimientoabiertoapi.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class BranchDTO {
    private Long branchId;

    @NotBlank
    private String name;

    private String address;
    private String phone;

    @NotBlank
    private String branchCode;
}
