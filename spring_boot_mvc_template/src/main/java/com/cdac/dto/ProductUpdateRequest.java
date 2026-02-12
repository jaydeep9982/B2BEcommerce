package com.cdac.dto;

import lombok.Data;
import org.springframework.web.multipart.MultipartFile;

import java.math.BigDecimal;

@Data
public class ProductUpdateRequest {
    private String name;
    private String description;
    private BigDecimal price;
    private Integer discount;
    private Integer stockQuantity;
    private Long subCategoryId;
    private MultipartFile image;
}