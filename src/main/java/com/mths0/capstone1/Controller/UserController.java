package com.mths0.capstone1.Controller;

import com.mths0.capstone1.Api.ApiResponse;
import com.mths0.capstone1.Model.User;
import com.mths0.capstone1.Service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping
    public ResponseEntity<?> getUsers() {
        return ResponseEntity.status(HttpStatus.OK).body(userService.getUsers());
    }

    @PostMapping
    public ResponseEntity<?> createUser(@Valid @RequestBody User user, Errors errors) {
        if (errors.hasErrors()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse(errors.getFieldError().getDefaultMessage()));
        }
        userService.createUser(user);
        return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse("User was created successfully"));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateUser(@PathVariable String id, @Valid @RequestBody User user, Errors errors) {
        if (errors.hasErrors()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse(errors.getFieldError().getDefaultMessage()));
        }
        if (userService.updateUser(id, user)) {
            return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse("User was updated successfully"));
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ApiResponse("User was not found"));
    }
    //! change any id to domainId
    @DeleteMapping("/{userId}")
    public ResponseEntity<?> deleteUser(@PathVariable String userId) {
        if (userService.deleteUser(userId)) {
            return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse("User was deleted successfully"));
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ApiResponse("User was not found"));
    }

    @PutMapping("/deposit/{userId}/{amount}")
    public ResponseEntity<?> deposit(@PathVariable String userId, @PathVariable Double amount) {

        int responseStatus = userService.deposit(userId, amount);

        if (responseStatus == -1) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ApiResponse("User was not found"));
        }
        if (responseStatus == -2) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse("Amount should be positive"));
        }
        return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse("Amount was updated successfully"));
    }

    @PutMapping("/subscribe/{userId}")
    public ResponseEntity<?> subscribe(@PathVariable String userId) {

        int responseStatus = userService.subscribe(userId);

        if (responseStatus == -1) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ApiResponse("User was not found"));
        }
        if (responseStatus == -2) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse("Balance is not enough"));
        }
        if (responseStatus == -3) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse("User is already premium"));
        }
        return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse("User is now a premium member and will be eligible to 15% discount"));
    }

    @GetMapping("/purchase-history/{userId}")
    public ResponseEntity<?> getPurchaseHistory(@PathVariable String userId) {
        ArrayList<String> history = userService.getPurchaseHistory(userId);

        if (history == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ApiResponse("User was not found"));
        }
        if (history.isEmpty()) {
            return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse("User has not done any purchases yet"));
        }
        return ResponseEntity.status(HttpStatus.OK).body(history);
    }


}
