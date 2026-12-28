package com.mths0.capstone1.Model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Product {

    @NotBlank(message = "id is required")
    private String id;

    @NotBlank(message = "name is required")
    @Size(min = 4, message = "name length should be more than 3")
    private String name;

    @NotNull(message = "price is required")
    @Positive(message = "price should be positive number")
    private Double price;

    @NotBlank(message = "category id is required")
    private String categoryId;

    private Integer numberOfSells;
}
