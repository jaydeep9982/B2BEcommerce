package com.cdac.service;

import com.cdac.dto.VendorDto;
import com.cdac.entity.Vendor;
import com.cdac.repository.VendorRepository;

import java.util.List;
import java.util.Objects;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class VendorService {

    @Autowired
    private VendorRepository vendorRepository;

    public Vendor getVendorById(Long id) {
        return vendorRepository.findById(Objects.requireNonNull(id, "Vendor Id must not be null"))
                .orElseThrow(() -> new RuntimeException("Vendor not found"));
    }

    @Transactional
    public Vendor updateVendor(Long id, VendorDto dto) {
        Vendor vendor = getVendorById(id);

        if (dto.getBusinessName() != null) {
            vendor.setShopName(dto.getBusinessName());
        }
        if (dto.getBusinessCategory() != null) {
            vendor.setBusinessCategory(dto.getBusinessCategory());
        }
        if (dto.getGstNumber() != null) {
            vendor.setGstNumber(dto.getGstNumber());
        }

        return vendorRepository.save(Objects.requireNonNull(vendor, "Vendor must not be null"));
    }

    @Transactional
    public void deleteVendor(Long id) {
        if (!vendorRepository.existsById(Objects.requireNonNull(id, "Vendor Id must not be null"))) {
            throw new RuntimeException("Vendor not found");
        }
        vendorRepository.deleteById(Objects.requireNonNull(id, "Vendor Id must not be null"));
    }

    public List<Vendor> getVendorAll() {
        return vendorRepository.findAll();
    }
}
