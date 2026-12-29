package com.mths0.capstone1.Controller;

import com.mths0.capstone1.Api.ApiResponse;
import com.mths0.capstone1.Model.MerchantStock;
import com.mths0.capstone1.Service.MerchantStockService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/merchant-stocks")
@RequiredArgsConstructor
public class MerchantStockController {

    private final MerchantStockService merchantStockService;

    @GetMapping
    public ResponseEntity<?> getMerchantStocks() {
        return ResponseEntity.status(HttpStatus.OK).body(merchantStockService.getMerchantStocks());
    }

    @PostMapping
    public ResponseEntity<?> createMerchantStock(@Valid @RequestBody MerchantStock merchantStock, Errors errors) {
        if (errors.hasErrors()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errors.getFieldError().getDefaultMessage());
        }

        int responseStatus = merchantStockService.createMerchantStock(merchantStock);

        if (responseStatus == -1) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse("Merchant id does not exist"));
        }

        if (responseStatus == -2) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse("Product id does not exist"));
        }
        return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse("Merchant Stock was created successfully"));
    }


    @PutMapping("/{id}")
    public ResponseEntity<?> updateMerchantStock(@PathVariable String id, @Valid @RequestBody MerchantStock merchantStock, Errors errors) {
        if (errors.hasErrors()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errors.getFieldError().getDefaultMessage());
        }

        int responseStatus = merchantStockService.updateMerchantStock(id, merchantStock);


        if (responseStatus == -1) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ApiResponse("Merchant Stock was not found"));
        }

        if (responseStatus == -2) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse("Merchant id does not exist"));
        }

        if (responseStatus == -3) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse("Product id does not exist"));
        }
        return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse("Merchant Stock was updated successfully"));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteMerchantStock(@PathVariable String id) {
        if (merchantStockService.deleteMerchantStock(id)) {
            return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse("Merchant Stock was deleted successfully"));

        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ApiResponse("Merchant Stock was not found"));
    }

    //! no need for merchantId
    // it is impossible to get merchant stock without both merchantId and productId, because many merchants can sell the same product
    @PutMapping("/add-stock/{merchantId}/{productId}/{quantity}")
    public ResponseEntity<?> addStock(@PathVariable String merchantId, @PathVariable String productId, @PathVariable Integer quantity) {
        int responseStatus = merchantStockService.addStock(merchantId, productId, quantity);

        if (responseStatus == -1) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ApiResponse("Merchant Stock was not found"));
        }
        if (responseStatus == -2) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse("Merchant id does not exist"));
        }
        if (responseStatus == -3) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse("Product id does not exist"));
        }
        if (responseStatus == -4) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse("quantity should at least 1"));
        }
        return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse("Merchant Stock amount was updated successfully"));
    }

    //! no need for merchantId
    // it is impossible to get merchant stock without both merchantId and productId, because many merchants can sell the same product
    @PutMapping("/buy/{userId}/{merchantId}/{productId}")
    public ResponseEntity<?> buyOneItem(@PathVariable String userId, @PathVariable String merchantId, @PathVariable String productId) {
        int responseStatus = merchantStockService.buyOneItem(userId, merchantId, productId);

        if (responseStatus == -1) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ApiResponse("Merchant Stock was not found"));
        }
        if (responseStatus == -2) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse("Merchant id does not exist"));
        }
        if (responseStatus == -3) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse("Product id does not exist"));
        }
        if (responseStatus == -4) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse("User was not found"));
        }
        if (responseStatus == -5) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse("There are no enough stock"));
        }
        if (responseStatus == -6) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse("User does not have enough balance"));
        }
        return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse("Merchant Stock amount was updated successfully"));
    }

    //! no need for merchantId
    // it is impossible to get merchant stock without both merchantId and productId, because many merchants can sell the same product
    @PutMapping("/buy-with-quantity/{userId}/{merchantId}/{productId}/{quantity}")
    public ResponseEntity<?> buyItems(@PathVariable String userId, @PathVariable String merchantId, @PathVariable String productId, @PathVariable Integer quantity) {
        int responseStatus = merchantStockService.buyItems(userId, merchantId, productId, quantity);

        if (responseStatus == -1) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ApiResponse("Merchant Stock was not found"));
        }
        if (responseStatus == -2) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse("Merchant id does not exist"));
        }
        if (responseStatus == -3) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse("Product id does not exist"));
        }
        if (responseStatus == -4) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse("User was not found"));
        }
        if (responseStatus == -5) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse("There are no enough stock"));
        }
        if (responseStatus == -6) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse("User does not have enough balance"));
        }
        if (responseStatus == -7) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse("Quantity should be at least 1"));
        }

        return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse("Merchant Stock amount was updated successfully"));
    }

    //! no need for merchantId
    // it is impossible to get merchant stock without both merchantId and productId, because many merchants can sell the same product
    @PutMapping("/gift/{userId}/{friendId}/{merchantId}/{productId}")
    public ResponseEntity<?> buyItemAsGift(@PathVariable String userId, @PathVariable String friendId, @PathVariable String merchantId, @PathVariable String productId) {
        int responseStatus = merchantStockService.buyItemAsGift(userId, friendId, merchantId, productId);

        if (responseStatus == -1) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ApiResponse("Merchant Stock was not found"));
        }
        if (responseStatus == -2) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse("Merchant id does not exist"));
        }
        if (responseStatus == -3) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse("Product id does not exist"));
        }
        if (responseStatus == -4) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse("User was not found"));
        }
        if (responseStatus == -5) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse("There are no enough stock"));
        }
        if (responseStatus == -6) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse("User does not have enough balance"));
        }
        if (responseStatus == -7) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse("Friend id does not exist"));
        }
        return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse("Gift sent successfully"));
    }

    //! no need for merchantId
    // it is impossible to get merchant stock without both merchantId and productId, because many merchants can sell the same product
    @PutMapping("/split/{userId}/{friendId}/{merchantId}/{productId}")
    public ResponseEntity<?> splitPurchase(@PathVariable String userId, @PathVariable String friendId, @PathVariable String merchantId, @PathVariable String productId) {
        int responseStatus = merchantStockService.split(userId, friendId, merchantId, productId);

        if (responseStatus == -1) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ApiResponse("Merchant Stock was not found"));
        }
        if (responseStatus == -2) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse("Merchant id does not exist"));
        }
        if (responseStatus == -3) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse("Product id does not exist"));
        }
        if (responseStatus == -4) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse("User was not found"));
        }
        if (responseStatus == -5) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse("There are no enough stock"));
        }
        if (responseStatus == -6) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse("User does not have enough balance"));
        }
        if (responseStatus == -7) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse("Friend id does not exist"));
        }
        if (responseStatus == -8) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse("Friend does not have enough balance"));
        }
        return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse("Split purchase completed successfully"));
    }


}
