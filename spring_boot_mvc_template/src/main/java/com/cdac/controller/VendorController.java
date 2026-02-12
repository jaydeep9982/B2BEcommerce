package com.cdac.controller;

import com.cdac.dto.ProductCreateRequest;
import com.cdac.dto.ProductUpdateRequest;
import com.cdac.dto.VendorDto;
import com.cdac.dto.VendorUpdateRequest;
import com.cdac.entity.OrderStatus;
import com.cdac.entity.Vendor;
import com.cdac.security.JwtUtils;
import com.cdac.service.OrderService;
import com.cdac.service.ProductService;
import com.cdac.service.VendorService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/vendor")
public class VendorController {

    @Autowired
    private ProductService productService;

    @Autowired
    private OrderService orderService;

    @Autowired
    private JwtUtils jwtUtils;

    @Autowired
    private VendorService vendorService;

    // Vendor adds product to their catalog
    @PostMapping(value = "/products", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<?> addProduct(
            @ModelAttribute ProductCreateRequest request,
            HttpServletRequest httpRequest) {
        try {
            Long vendorId = extractVendorIdFromToken(httpRequest);
            request.setVendorId(vendorId);

            return ResponseEntity.ok(productService.addProduct(
                    request.getName(),
                    request.getDescription(),
                    request.getPrice(),
                    request.getDiscount(),
                    request.getStockQuantity(),
                    request.getSubCategoryId(),
                    vendorId,
                    request.getImage()));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping("/products")
    public ResponseEntity<?> getMyProducts(HttpServletRequest httpRequest) {
        try {
            Long vendorId = extractVendorIdFromToken(httpRequest);
            return ResponseEntity.ok(productService.getProductsByVendor(vendorId));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PutMapping(value = "/products/{id}", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<?> updateProduct(
            @PathVariable Long id,
            @ModelAttribute ProductUpdateRequest request) {
        try {
            return ResponseEntity.ok(productService.updateProduct(
                    id,
                    request.getName(),
                    request.getDescription(),
                    request.getPrice(),
                    request.getDiscount(),
                    request.getStockQuantity(),
                    request.getSubCategoryId(),
                    request.getImage()));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @DeleteMapping("/products/{id}")
    public ResponseEntity<?> deleteProduct(@PathVariable Long id) {
        try {
            productService.deleteProduct(id);
            return ResponseEntity.ok("Product deleted successfully");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping("/orders")
    public ResponseEntity<?> getMyOrders(HttpServletRequest httpRequest) {
        try {
            Long vendorId = extractVendorIdFromToken(httpRequest);
            return ResponseEntity.ok(orderService.getOrdersByVendor(vendorId));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getVendorById(@PathVariable Long id) {
        try {
            Vendor vendor = vendorService.getVendorById(id);
            return ResponseEntity.ok(vendor);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @Transactional
    @PutMapping("/{id}")
    public ResponseEntity<?> updateVendor(@PathVariable Long id, @RequestBody VendorUpdateRequest request) {
        try {
            VendorDto dto = new VendorDto();
            dto.setBusinessName(request.getBusinessName());
            dto.setBusinessCategory(request.getBusinessCategory());
            dto.setGstNumber(request.getGstNumber());

            Vendor updatedVendor = vendorService.updateVendor(id, dto);
            return ResponseEntity.ok(updatedVendor);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PutMapping("/orders/{id}/status")
    public ResponseEntity<?> updateOrderStatus(@PathVariable Long id, @RequestParam OrderStatus status) {
        try {
            return ResponseEntity.ok(orderService.updateOrderStatus(id, status));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // Extracts vendor ID from JWT token to ensure resource ownership
    private Long extractVendorIdFromToken(HttpServletRequest request) {
        String token = jwtUtils.extractTokenFromRequest(request);
        return jwtUtils.extractUserId(token);
    }
}