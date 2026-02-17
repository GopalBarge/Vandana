package com.vanni.us.controller;

import com.vanni.us.entity.Role;
import com.vanni.us.response.ApiResponse;
import com.vanni.us.service.RoleService;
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

@RestController
@RequestMapping("/api/v1/roles")
@RequiredArgsConstructor
@Tag(name = "Role Management", description = "APIs for managing roles")
public class RoleController {

    private final RoleService roleService;

    @PostMapping
    @Operation(summary = "Create a new role", description = "Create a new role with provided details")
    public ResponseEntity<ApiResponse<Role>> createRole(@RequestBody Role role) {
        Role createdRole = roleService.create(role);
        return ResponseEntity.status(HttpStatus.CREATED)
            .body(ApiResponse.success("Role created successfully", createdRole));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get role by ID", description = "Fetch a specific role by their ID")
    public ResponseEntity<ApiResponse<Role>> getRoleById(@PathVariable Long id) {
        Role role = roleService.getById(id);
        return ResponseEntity.ok(ApiResponse.success("Role fetched successfully", role));
    }

    @GetMapping
    @Operation(summary = "Get all roles with pagination", description = "Retrieve all roles with pagination and sorting support")
    public ResponseEntity<ApiResponse<Page<Role>>> getAllRoles(
        @PageableDefault(size = 20, page = 0, sort = "id", direction = Sort.Direction.DESC)
        Pageable pageable) {
        Page<Role> roles = roleService.getAll(pageable.getPageNumber(), pageable.getPageSize());
        return ResponseEntity.ok(ApiResponse.success("Roles fetched successfully", roles));
    }

    @GetMapping("/by-name")
    @Operation(summary = "Get role by name", description = "Fetch a role by their name")
    public ResponseEntity<ApiResponse<Role>> getRoleByName(@RequestParam String name) {
        return roleService.findByName(name)
            .map(role -> ResponseEntity.ok(ApiResponse.success("Role fetched successfully", role)))
            .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update role", description = "Update an existing role's details")
    public ResponseEntity<ApiResponse<Role>> updateRole(
        @PathVariable Long id,
        @RequestBody Role role) {
        Role updatedRole = roleService.update(id, role);
        return ResponseEntity.ok(ApiResponse.success("Role updated successfully", updatedRole));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete role", description = "Delete a role by their ID")
    public ResponseEntity<ApiResponse<Void>> deleteRole(@PathVariable Long id) {
        roleService.delete(id);
        return ResponseEntity.ok(ApiResponse.success("Role deleted successfully", null));
    }
}

