package com.aasencio.conocimientoabiertoapi.services;

import com.aasencio.conocimientoabiertoapi.dto.ProductDTO;
import com.aasencio.conocimientoabiertoapi.models.Product;
import com.aasencio.conocimientoabiertoapi.repositories.ProductRepository;
import com.aasencio.conocimientoabiertoapi.repositories.SaleDetailRepository;
import com.aasencio.conocimientoabiertoapi.exceptions.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProductService {
    private final ProductRepository productRepository;
    private final SaleDetailRepository saleDetailRepository;

    public ProductDTO create(ProductDTO dto) {
        if (productRepository.existsByBarcode(dto.getBarcode())) {
            throw new BadRequestException("Barcode ya existe");
        }
        Product p = new Product();
        p.setName(dto.getName());
        p.setCategory(dto.getCategory());
        p.setPrice(dto.getPrice());
        p.setBarcode(dto.getBarcode());
        Product saved = productRepository.save(p);
        dto.setProductId(saved.getProductId());
        return dto;
    }

    public List<ProductDTO> findAll() {
        return productRepository.findAll().stream().map(this::toDto).collect(Collectors.toList());
    }

    public List<ProductDTO> findByCategory(String category) {
        return productRepository.findByCategory(category).stream().map(this::toDto).collect(Collectors.toList());
    }

    public ProductDTO findByIdDto(Long id) {
        Product p = productRepository.findById(id).orElseThrow(() -> new NotFoundException("Producto no encontrado"));
        return toDto(p);
    }

    @Transactional
    public ProductDTO update(Long id, ProductDTO dto) {
        Product p = productRepository.findById(id).orElseThrow(() -> new NotFoundException("Producto no encontrado"));
        p.setName(dto.getName());
        p.setCategory(dto.getCategory());
        p.setPrice(dto.getPrice());
        p.setBarcode(dto.getBarcode());
        Product saved = productRepository.save(p);
        return toDto(saved);
    }

    public void delete(Long id) {
        Product p = productRepository.findById(id).orElseThrow(() -> new NotFoundException("Producto no encontrado"));
        if (saleDetailRepository.existsByProduct(p)) {
            throw new BadRequestException("No se puede eliminar un producto con ventas asociadas");
        }
        productRepository.delete(p);
    }

    private ProductDTO toDto(Product p) {
        ProductDTO dto = new ProductDTO();
        dto.setProductId(p.getProductId());
        dto.setName(p.getName());
        dto.setCategory(p.getCategory());
        dto.setPrice(p.getPrice());
        dto.setBarcode(p.getBarcode());
        return dto;
    }
}
