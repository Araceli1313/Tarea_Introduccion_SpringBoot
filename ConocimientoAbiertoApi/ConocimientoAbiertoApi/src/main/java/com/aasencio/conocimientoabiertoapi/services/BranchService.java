package com.aasencio.conocimientoabiertoapi.services;

import com.aasencio.conocimientoabiertoapi.dto.BranchDTO;
import com.aasencio.conocimientoabiertoapi.models.Branch;
import com.aasencio.conocimientoabiertoapi.repositories.BranchRepository;
import com.aasencio.conocimientoabiertoapi.exceptions.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class BranchService {
    private final BranchRepository branchRepository;

    public BranchDTO create(BranchDTO dto) {
        if (branchRepository.existsByBranchCode(dto.getBranchCode())) {
            throw new BadRequestException("branchCode ya existe");
        }
        Branch b = new Branch();
        b.setName(dto.getName());
        b.setAddress(dto.getAddress());
        b.setPhone(dto.getPhone());
        b.setBranchCode(dto.getBranchCode());
        Branch saved = branchRepository.save(b);
        dto.setBranchId(saved.getBranchId());
        return dto;
    }

    public List<BranchDTO> findAll() {
        return branchRepository.findAll().stream().map(b -> {
            BranchDTO dto = new BranchDTO();
            dto.setBranchId(b.getBranchId());
            dto.setName(b.getName());
            dto.setAddress(b.getAddress());
            dto.setPhone(b.getPhone());
            dto.setBranchCode(b.getBranchCode());
            return dto;
        }).collect(Collectors.toList());
    }

    public BranchDTO findByIdDto(Long id) {
        Branch b = branchRepository.findById(id).orElseThrow(() -> new NotFoundException("Sucursal no encontrada"));
        BranchDTO dto = new BranchDTO();
        dto.setBranchId(b.getBranchId());
        dto.setName(b.getName());
        dto.setAddress(b.getAddress());
        dto.setPhone(b.getPhone());
        dto.setBranchCode(b.getBranchCode());
        return dto;
    }

    @Transactional
    public BranchDTO update(Long id, BranchDTO dto) {
        Branch b = branchRepository.findById(id).orElseThrow(() -> new NotFoundException("Sucursal no encontrada"));
        b.setName(dto.getName());
        b.setAddress(dto.getAddress());
        b.setPhone(dto.getPhone());
        b.setBranchCode(dto.getBranchCode());
        Branch saved = branchRepository.save(b);
        dto.setBranchId(saved.getBranchId());
        return dto;
    }

    public void delete(Long id) {
        Branch b = branchRepository.findById(id).orElseThrow(() -> new NotFoundException("Sucursal no encontrada"));
        if (b.getSales() != null && !b.getSales().isEmpty()) {
            throw new BadRequestException("No se puede eliminar una sucursal con ventas registradas");
        }
        branchRepository.delete(b);
    }
}
