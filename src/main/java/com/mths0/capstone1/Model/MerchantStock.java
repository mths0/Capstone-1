package com.mths0.capstone1.Model;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class MerchantStock {

    @NotBlank(message = "id is required")
    private String id;

    @NotBlank(message = "product id is required")
    private String productId;

    @NotBlank(message = "merchant id is required")
    private String merchantId;




}
