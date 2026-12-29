package com.mths0.capstone1.Controller;

import com.mths0.capstone1.Api.ApiResponse;
import com.mths0.capstone1.Model.Product;
import com.mths0.capstone1.Service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @GetMapping
    public ResponseEntity<?> getProducts() {
        return ResponseEntity.status(HttpStatus.OK).body(productService.getProducts());
    }

    @PostMapping
    public ResponseEntity<?> createProduct(@Valid @RequestBody Product product, Errors errors) {
        if (errors.hasErrors()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errors.getFieldError().getDefaultMessage());
        }
        if (productService.createProduct(product)) {
            return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse("Product was created successfully"));
        }
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse("Category does not exist"));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateProduct(@PathVariable String id, @Valid @RequestBody Product updatedProduct, Errors errors) {
        if (errors.hasErrors()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errors.getFieldError().getDefaultMessage());
        }

        int responseStatus = productService.updateProduct(id, updatedProduct);

        if (responseStatus == -1) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ApiResponse("Product was not found"));
        }
        if (responseStatus == -2) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse("Category does not exist"));
        }

        return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse("Product was updated successfully"));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteProduct(@PathVariable String id) {
        if (productService.deleteProduct(id)) {
            return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse("Product was deleted successfully"));
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ApiResponse("Product was not found"));
    }


    @GetMapping("/get-products-by-category/{productId}")
    public ResponseEntity<?> getProductsByCategory(@PathVariable String productId) {
        ArrayList<Product> products = productService.getProductsByCategory(productId);

        if (products.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ApiResponse("Product was not found"));
        }
        return ResponseEntity.status(HttpStatus.OK).body(products);
    }

    @GetMapping("/get-lowest-price-product")
    public ResponseEntity<?> getLowestPriceProduct() {
        Product product = productService.getLowestPriceProduct();
        if (product == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ApiResponse("There are no products yet"));
        }
        return ResponseEntity.status(HttpStatus.OK).body(product);
    }

    @GetMapping("/get-highest-price-product")
    public ResponseEntity<?> getHighestPriceProduct() {
        Product product = productService.getHighestPriceProduct();
        if (product == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ApiResponse("There are no products yet"));
        }
        return ResponseEntity.status(HttpStatus.OK).body(product);
    }

    @GetMapping("/get-products-by-price-range/{price}")
    public ResponseEntity<?> getProductsByPriceRange(@PathVariable Double price) {
        ArrayList<Product> products = productService.getProductsByPriceRange(price);

        if (products == null) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse("Price should be a positive number"));
        }
        if (products.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ApiResponse("No product was found"));
        }
        return ResponseEntity.status(HttpStatus.OK).body(products);
    }

    @GetMapping("/get-products-by-category-title/{categoryTitle}")
    public ResponseEntity<?> getProductsByCategoryTitle(@PathVariable String categoryTitle) {
        ArrayList<Product> products = productService.getProductsByCategoryTitle(categoryTitle);

        if (products == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ApiResponse("Category does not exist"));
        }
        if (products.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ApiResponse("No product was found"));
        }
        return ResponseEntity.status(HttpStatus.OK).body(products);
    }

    @GetMapping("/get-products-by-category-title-and-by-price-range/{categoryTitle}/{price}")
    public ResponseEntity<?> getProductsByCategoryTitleAndPriceRange(@PathVariable String categoryTitle, @PathVariable Double price) {
        ArrayList<Product> products = productService.getProductsByCategoryTitleAndPriceRange(categoryTitle, price);

        if (products == null) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse("Category was not found or Price should be a positive number"));
        }
        if (products.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ApiResponse("No product was found"));
        }
        return ResponseEntity.status(HttpStatus.OK).body(products);
    }

    @GetMapping("/get-best-seller-products")
    public ResponseEntity<?> getTopSoldProducts() {
        ArrayList<Product> result = productService.getTopProducts(Integer.MAX_VALUE); // to return all product sorted

        if (result == null || result.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ApiResponse("No product was found"));
        }
        return ResponseEntity.status(HttpStatus.OK).body(result);
    }

    @GetMapping("/get-best-seller-products/{numberOfProducts}")
    public ResponseEntity<?> getTopSoldProducts(@PathVariable Integer numberOfProducts) {
        ArrayList<Product> result = productService.getTopProducts(numberOfProducts);

        if (result == null || result.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ApiResponse("No product was found"));
        }
        return ResponseEntity.status(HttpStatus.OK).body(result);

    }


}
