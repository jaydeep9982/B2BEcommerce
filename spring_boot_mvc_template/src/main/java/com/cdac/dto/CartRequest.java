package com.cdac.dto;

import lombok.Data;

/**
 * Request DTO for adding products to shopping cart.
 * Contains the product identifier and desired quantity.
 */
@Data
public class CartRequest {
    private Long productId;
    private Integer quantity;
}
