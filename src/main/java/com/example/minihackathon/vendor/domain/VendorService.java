package com.example.minihackathon.vendor.domain;

import com.example.minihackathon.exception.ResourceNotFoundException;
import com.example.minihackathon.vendor.infrastructure.VendorRepository;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class VendorService {
    private final ModelMapper modelMapper;
    private final VendorRepository vendorRepository;



    public Vendor findById(Long id){
        return vendorRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("Vendor not found"));
    }


    public Vendor createVendor(Vendor vendor){
        return vendorRepository.save(vendor);
    }

}
