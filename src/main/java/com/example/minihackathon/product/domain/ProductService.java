package com.example.minihackathon.product.domain;

import com.example.minihackathon.exception.ResourceNotFoundException;
import com.example.minihackathon.product.dto.ProductDTO;
import com.example.minihackathon.product.dto.ProductResponseDto;
import com.example.minihackathon.product.infrastructure.ProductRepository;
import com.example.minihackathon.vendor.domain.Vendor;
import com.example.minihackathon.vendor.domain.VendorService;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class ProductService {
    private final ProductRepository productRepository;
    private final VendorService vendorService;
    private final ModelMapper modelMapper;

    public ProductResponseDto convertToDto(Product product) {
        ProductResponseDto res = modelMapper.map(product, ProductResponseDto.class);
        res.setVendorName(product.getVendor().getName());
        return res;
    }

    public Product convertToEntity(ProductDTO productDTO) {
        Product entity = modelMapper.map(productDTO, Product.class);
        Vendor vendor = vendorService.findById(productDTO.getVendorId());
        entity.setVendor(vendor);
        return entity;
    }

    public ProductResponseDto createProduct(ProductDTO productDTO) {
        Product product = convertToEntity(productDTO);
        product.setId(null);
        Product savedProduct = productRepository.save(product);
        return convertToDto(savedProduct);
    }

    public Product findById(Long id) {
        return productRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Product not found"));
    }

    public List<ProductResponseDto> getAllProducts() {
        List<Product> products = productRepository.findAll();
        return products.stream().map(this::convertToDto).toList();
    }

}
