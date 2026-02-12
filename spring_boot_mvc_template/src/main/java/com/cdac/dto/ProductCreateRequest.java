package com.cdac.dto;

import lombok.Data;
import org.springframework.web.multipart.MultipartFile;

import java.math.BigDecimal;

/**
 * Request DTO for creating a new product.
 * Handles multipart form data including product details and image upload.
 */
@Data
public class ProductCreateRequest {
    private String name;
    private String description;
    private BigDecimal price;
    private Integer discount;
    private Integer stockQuantity;
    private Long subCategoryId;
    private Long vendorId;
    private MultipartFile image;
}
