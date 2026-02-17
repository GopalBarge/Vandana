package com.vanni.us.controller;

import com.vanni.us.entity.User;
import com.vanni.us.response.ApiResponse;
import com.vanni.us.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
@Tag(name = "User Management", description = "APIs for managing users")
public class UserController {

    private final UserService userService;

    @PostMapping
    @Operation(summary = "Create a new user", description = "Create a new user with provided details")
    public ResponseEntity<ApiResponse<User>> createUser(@RequestBody User user) {
        User createdUser = userService.create(user);
        return ResponseEntity.status(HttpStatus.CREATED)
            .body(ApiResponse.success("User created successfully", createdUser));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get user by ID", description = "Fetch a specific user by their ID")
    public ResponseEntity<ApiResponse<User>> getUserById(@PathVariable Long id) {
        User user = userService.getById(id);
        return ResponseEntity.ok(ApiResponse.success("User fetched successfully", user));
    }

    @GetMapping
    @Operation(summary = "Get all users with pagination", description = "Retrieve all users with pagination and sorting support")
    public ResponseEntity<ApiResponse<Page<User>>> getAllUsers(
        @PageableDefault(size = 20, page = 0, sort = "id", direction = Sort.Direction.DESC)
        Pageable pageable) {
        Page<User> users = userService.getAll(pageable.getPageNumber(), pageable.getPageSize());
        return ResponseEntity.ok(ApiResponse.success("Users fetched successfully", users));
    }

    @GetMapping("/search")
    @Operation(summary = "Search users", description = "Search users by name or email")
    public ResponseEntity<ApiResponse<Page<User>>> searchUsers(
        @RequestParam String search,
        @PageableDefault(size = 20, page = 0, sort = "id", direction = Sort.Direction.DESC)
        Pageable pageable) {
        Page<User> users = userService.searchUsers(search, pageable);
        return ResponseEntity.ok(ApiResponse.success("Users search completed", users));
    }

    @GetMapping("/active")
    @Operation(summary = "Get active users", description = "Retrieve all active users with pagination")
    public ResponseEntity<ApiResponse<Page<User>>> getActiveUsers(
        @RequestParam Boolean active,
        @PageableDefault(size = 20, page = 0, sort = "id", direction = Sort.Direction.DESC)
        Pageable pageable) {
        Page<User> users = userService.findByActive(active, pageable);
        return ResponseEntity.ok(ApiResponse.success("Active users fetched successfully", users));
    }

    @GetMapping("/by-email")
    @Operation(summary = "Get user by email", description = "Fetch a user by their email address")
    public ResponseEntity<ApiResponse<User>> getUserByEmail(@RequestParam String email) {
        return userService.findByEmail(email)
            .map(user -> ResponseEntity.ok(ApiResponse.success("User fetched successfully", user)))
            .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/company/{companyId}")
    @Operation(summary = "Get users by company", description = "Retrieve all users belonging to a specific company")
    public ResponseEntity<ApiResponse<List<User>>> getUsersByCompany(@PathVariable Long companyId) {
        List<User> users = userService.findByCompanyId(companyId);
        return ResponseEntity.ok(ApiResponse.success("Company users fetched successfully", users));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update user", description = "Update an existing user's details")
    public ResponseEntity<ApiResponse<User>> updateUser(
        @PathVariable Long id,
        @RequestBody User user) {
        User updatedUser = userService.update(id, user);
        return ResponseEntity.ok(ApiResponse.success("User updated successfully", updatedUser));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete user", description = "Delete a user by their ID")
    public ResponseEntity<ApiResponse<Void>> deleteUser(@PathVariable Long id) {
        userService.delete(id);
        return ResponseEntity.ok(ApiResponse.success("User deleted successfully", null));
    }
}


