package com.example.minihackathon.product.domain;

import com.example.minihackathon.product.infrastructure.ProductRepository;
import com.example.minihackathon.product.dto.ProductDTO;
import com.example.minihackathon.vendor.infrastructure.VendorRepository;
import com.example.minihackathon.vendor.domain.Vendor;
import com.example.minihackathon.product.domain.Product;
import com.example.minihackathon.exception.ProductNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProductService {
    @Autowired
    private ProductRepository productRepository;
    @Autowired
    private VendorRepository vendorRepository;

    public ProductDTO createProduct(ProductDTO dto) {
        Vendor vendor = vendorRepository.findById(dto.getId())
                .orElseThrow(() -> new ProductNotFoundException("Vendedor no encontrado"));
        Product product = new Product();
        product.setName(dto.getName());
        product.setPrice(dto.getPrice());
        product.setStock(dto.getStock().longValue());
        product.setVendor(vendor);
        productRepository.save(product);
        return toDTO(product);
    }

    public List<ProductDTO> getAllProductsWithVendorNameAndStock() {
        return productRepository.findAll().stream()
                .filter(p -> p.getStock() > 0)
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    private ProductDTO toDTO(Product product) {
        return new ProductDTO(
                product.getId(),
                product.getName(),
                product.getPrice(),
                Math.toIntExact(product.getStock()),
                product.getVendor().getName()
        );
    }
}

