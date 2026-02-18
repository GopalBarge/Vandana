package com.vanni.us.controller;

import com.vanni.us.dto.UserDTO;
import com.vanni.us.entity.User;
import com.vanni.us.mapper.UserMapper;
import com.vanni.us.response.ApiResponse;
import com.vanni.us.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
@Tag(name = "User Management", description = "APIs for managing users")
@Slf4j
public class UserController {

    private final UserService userService;
    private final UserMapper userMapper;

    @PostMapping
    @Operation(summary = "Create a new user", description = "Create a new user with provided details")
    public ResponseEntity<ApiResponse<UserDTO>> createUser(@RequestBody UserDTO user) {
        log.info("Creating new user with email: {}", user.getEmail());
        Optional<UserDTO> createdUser = userService.createUser(user);
        return ResponseEntity.status(HttpStatus.CREATED)
            .body(ApiResponse.success("User created successfully", createdUser.orElse(null)));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get user by ID", description = "Fetch a specific user by their ID")
    public ResponseEntity<ApiResponse<UserDTO>> getUserById(@PathVariable Long id) {
        log.info("Fetching user with ID: {}", id);
        User user = userService.getById(id);
        return ResponseEntity.ok(ApiResponse.success("User fetched successfully", userMapper.toDTO(user)));
    }

    @GetMapping
    @Operation(summary = "Get all users with pagination", description = "Retrieve all users with pagination and sorting support")
    public ResponseEntity<ApiResponse<Page<UserDTO>>> getAllUsers(
        @PageableDefault(size = 20, page = 0, sort = "id", direction = Sort.Direction.DESC)
        Pageable pageable) {
        log.info("Fetching all users with pagination: page={}, size={}", pageable.getPageNumber(), pageable.getPageSize());
        Page<User> users = userService.getAll(pageable.getPageNumber(), pageable.getPageSize());
        Page<UserDTO> userDTOs = users.map(userMapper::toDTO);
        return ResponseEntity.ok(ApiResponse.success("Users fetched successfully", userDTOs));
    }

    @GetMapping("/search")
    @Operation(summary = "Search users", description = "Search users by name or email")
    public ResponseEntity<ApiResponse<Page<UserDTO>>> searchUsers(
        @RequestParam String search,
        @PageableDefault(size = 20, page = 0, sort = "id", direction = Sort.Direction.DESC)
        Pageable pageable) {
        log.info("Searching users with keyword: {}", search);
        Page<User> users = userService.searchUsers(search, pageable);
        Page<UserDTO> userDTOs = users.map(userMapper::toDTO);
        return ResponseEntity.ok(ApiResponse.success("Users search completed", userDTOs));
    }

    @GetMapping("/active")
    @Operation(summary = "Get active users", description = "Retrieve all active users with pagination")
    public ResponseEntity<ApiResponse<Page<UserDTO>>> getActiveUsers(
        @RequestParam Boolean active,
        @PageableDefault(size = 20, page = 0, sort = "id", direction = Sort.Direction.DESC)
        Pageable pageable) {
        log.info("Fetching active users with status: {}", active);
        Page<User> users = userService.findByActive(active, pageable);
        Page<UserDTO> userDTOs = users.map(userMapper::toDTO);
        return ResponseEntity.ok(ApiResponse.success("Active users fetched successfully", userDTOs));
    }

    @GetMapping("/by-email")
    @Operation(summary = "Get user by email", description = "Fetch a user by their email address")
    public ResponseEntity<ApiResponse<UserDTO>> getUserByEmail(@RequestParam String email) {
        log.info("Fetching user by email: {}", email);
        return userService.findByEmail(email)
            .map(user -> ResponseEntity.ok(ApiResponse.success("User fetched successfully", userMapper.toDTO(user))))
            .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/company/{companyId}")
    @Operation(summary = "Get users by company", description = "Retrieve all users belonging to a specific company")
    public ResponseEntity<ApiResponse<List<UserDTO>>> getUsersByCompany(@PathVariable Long companyId) {
        log.info("Fetching users for company ID: {}", companyId);
        List<User> users = userService.findByCompanyId(companyId);
        List<UserDTO> userDTOs = users.stream()
            .map(userMapper::toDTO)
            .collect(Collectors.toList());
        return ResponseEntity.ok(ApiResponse.success("Company users fetched successfully", userDTOs));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update user", description = "Update an existing user's details")
    public ResponseEntity<ApiResponse<UserDTO>> updateUser(
        @PathVariable Long id,
        @RequestBody User user) {
        log.info("Updating user with ID: {}", id);
        User updatedUser = userService.update(id, user);
        return ResponseEntity.ok(ApiResponse.success("User updated successfully", userMapper.toDTO(updatedUser)));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete user", description = "Delete a user by their ID")
    public ResponseEntity<ApiResponse<Void>> deleteUser(@PathVariable Long id) {
        log.info("Deleting user with ID: {}", id);
        userService.delete(id);
        return ResponseEntity.ok(ApiResponse.success("User deleted successfully", null));
    }
}


