package com.mths0.capstone1.Model;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.HashMap;

@Data
@AllArgsConstructor
public class User {

    @NotBlank(message = "id is required")
    private String id;

    @NotBlank(message = "username is required")
    @Size(min = 5, message = "username length should be at least 5")
    private String username;

    @NotBlank(message = "password is required")
    @Pattern(regexp = "^(?=.*[A-Za-z])(?=.*\\d)[A-Za-z\\d]{6,}$", message = "password should be at least 6 characters with letters and digits")
    private String password;

    @NotBlank(message = "email is required")
    @Email(message = "email is not valid")
    private String email;

    @NotBlank(message = "role is required")
    @Pattern(regexp = "^[Cc]ustomer|[Aa]dmin$", message = "role should be eather Admin or Customer")
    private String role;

    @NotNull(message = "balance is required")
    @PositiveOrZero(message = "balance should be positive or zero")
    private Double balance;


    private Boolean isPremium;

    private HashMap<String, String> history;


}
