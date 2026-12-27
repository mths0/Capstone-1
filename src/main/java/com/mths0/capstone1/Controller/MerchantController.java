package com.mths0.capstone1.Controller;

import com.mths0.capstone1.Api.ApiResponse;
import com.mths0.capstone1.Model.Merchant;
import com.mths0.capstone1.Service.MerchantService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/merchants")
@RequiredArgsConstructor
public class MerchantController {

    private final MerchantService merchantService;

    @GetMapping
    public ResponseEntity<?> getMerchants() {
        return ResponseEntity.status(HttpStatus.OK).body(merchantService.getMerchants());
    }

    @PostMapping
    public ResponseEntity<?> createMerchant(@Valid @RequestBody Merchant merchant, Errors errors) {
        if (errors.hasErrors()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errors.getFieldError().getDefaultMessage());
        }
        merchantService.createMerchant(merchant);
        return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse("Merchant was created successfully"));
    }


    @PutMapping("/{id}")
    public ResponseEntity<?> updateMerchant(@PathVariable String id, @Valid @RequestBody Merchant merchant, Errors errors) {
        if (errors.hasErrors()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errors.getFieldError().getDefaultMessage());
        }
        if (merchantService.updateMerchant(id, merchant)) {
            return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse("Merchant was created successfully"));

        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ApiResponse("Merchant was not found"));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteMerchant(@PathVariable String id) {
        if (merchantService.deleteMerchant(id)) {
            return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse("Merchant was deleted successfully"));

        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ApiResponse("Merchant was not found"));
    }


}
