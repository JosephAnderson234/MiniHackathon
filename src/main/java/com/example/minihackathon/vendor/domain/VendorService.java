package com.example.minihackathon.vendor.domain;

import com.example.minihackathon.vendor.infrastructure.VendorRepository;
import com.example.minihackathon.exception.VendorNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class VendorService {
    @Autowired
    private VendorRepository vendorRepository;

    public Vendor createVendor(Vendor vendor) {
        return vendorRepository.save(vendor);
    }

    public Vendor getVendorById(Long id) {
        return vendorRepository.findById(id)
                .orElseThrow(() -> new VendorNotFoundException("Vendedor no encontrado"));
    }
}

