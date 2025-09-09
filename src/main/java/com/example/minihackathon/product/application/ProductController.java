package com.example.minihackathon.product.application;

import com.example.minihackathon.product.domain.ProductService;
import com.example.minihackathon.product.dto.ProductDTO;
import com.example.minihackathon.product.dto.ProductResponseDto;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/products")
@AllArgsConstructor
public class ProductController {
    private final ProductService productService;


    @PostMapping("/")
    public ResponseEntity<ProductResponseDto> createProduct(@RequestBody ProductDTO productDTO){
        return ResponseEntity.ok(productService.createProduct(productDTO));
    }

    @GetMapping("/")
    public ResponseEntity<List<ProductResponseDto>> getAllProducts(){
        return ResponseEntity.ok(productService.getAllProducts());
    }

}
