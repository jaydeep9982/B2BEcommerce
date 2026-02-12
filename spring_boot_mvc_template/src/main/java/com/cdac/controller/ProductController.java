package com.cdac.controller;

import com.cdac.dto.ProductCreateRequest;
import com.cdac.dto.ProductUpdateRequest;
import com.cdac.entity.Product;
import com.cdac.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    @Autowired
    private ProductService productService;

    @GetMapping
    public List<Product> getAllProducts() {
        return productService.getAllProducts();
    }

    // Creates new product with image upload support
    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public Product addProduct(@ModelAttribute ProductCreateRequest request) {
        return productService.addProduct(
                request.getName(),
                request.getDescription(),
                request.getPrice(),
                request.getDiscount(),
                request.getStockQuantity(),
                request.getSubCategoryId(),
                request.getVendorId(),
                request.getImage());
    }

    // Updates product details, optionally replaces image
    @PutMapping(value = "/{id}", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public Product updateProduct(
            @PathVariable Long id,
            @ModelAttribute ProductUpdateRequest request) {

        return productService.updateProduct(
                id,
                request.getName(),
                request.getDescription(),
                request.getPrice(),
                request.getDiscount(),
                request.getStockQuantity(),
                request.getSubCategoryId(),
                request.getImage());
    }

    @GetMapping("/vendor/{vendorId}")
    public List<Product> getProductsByVendor(@PathVariable Long vendorId) {
        return productService.getProductsByVendor(vendorId);
    }

    @GetMapping("/category/{categoryId}")
    public List<Product> getProductsByCategory(@PathVariable Long categoryId) {
        return productService.getProductsByCategory(categoryId);
    }

    @GetMapping("/subcategory/{subCategoryId}")
    public List<Product> getProductsBySubCategory(@PathVariable Long subCategoryId) {
        return productService.getProductsBySubCategory(subCategoryId);
    }

    @GetMapping("/featured")
    public List<Product> getFeaturedProducts() {
        return productService.getFeaturedProducts();
    }

    @DeleteMapping("/{id}")
    public void deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id);
    }
}
