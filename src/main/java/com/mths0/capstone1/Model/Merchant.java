package com.mths0.capstone1.Model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Merchant {

    @NotBlank(message = "id is required")
    private String id;

    @NotBlank(message = "name is required")
    @Size(min = 3, message = "name length should be more than 3")
    private String name;

}
