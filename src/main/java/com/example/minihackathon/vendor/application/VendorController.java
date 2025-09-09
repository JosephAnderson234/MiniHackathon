package com.example.minihackathon.vendor.application;

import com.example.minihackathon.vendor.domain.Vendor;
import com.example.minihackathon.vendor.domain.VendorService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/v1/vendors")
@AllArgsConstructor
public class VendorController {

    private final VendorService vendorService;

    @PostMapping("/")
    public ResponseEntity<Vendor> createVendor(@RequestBody Vendor vendor){
        return ResponseEntity.ok(vendorService.createVendor(vendor));
    }

}
