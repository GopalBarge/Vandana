package com.vanni.us.controller;

import com.vanni.us.entity.Address;
import com.vanni.us.response.ApiResponse;
import com.vanni.us.service.AddressService;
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
@RequestMapping("/api/v1/addresses")
@RequiredArgsConstructor
@Tag(name = "Address Management", description = "APIs for managing addresses")
public class AddressController {

    private final AddressService addressService;

    @PostMapping
    @Operation(summary = "Create a new address", description = "Create a new address with provided details")
    public ResponseEntity<ApiResponse<Address>> createAddress(@RequestBody Address address) {
        Address createdAddress = addressService.create(address);
        return ResponseEntity.status(HttpStatus.CREATED)
            .body(ApiResponse.success("Address created successfully", createdAddress));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get address by ID", description = "Fetch a specific address by their ID")
    public ResponseEntity<ApiResponse<Address>> getAddressById(@PathVariable Long id) {
        Address address = addressService.getById(id);
        return ResponseEntity.ok(ApiResponse.success("Address fetched successfully", address));
    }

    @GetMapping
    @Operation(summary = "Get all addresses with pagination", description = "Retrieve all addresses with pagination and sorting support")
    public ResponseEntity<ApiResponse<Page<Address>>> getAllAddresses(
        @PageableDefault(size = 20, page = 0, sort = "id", direction = Sort.Direction.DESC)
        Pageable pageable) {
        Page<Address> addresses = addressService.getAll(pageable.getPageNumber(), pageable.getPageSize());
        return ResponseEntity.ok(ApiResponse.success("Addresses fetched successfully", addresses));
    }

    @GetMapping("/city/{city}")
    @Operation(summary = "Get addresses by city", description = "Retrieve all addresses in a specific city")
    public ResponseEntity<ApiResponse<List<Address>>> getAddressesByCity(@PathVariable String city) {
        List<Address> addresses = addressService.findByCity(city);
        return ResponseEntity.ok(ApiResponse.success("Addresses by city fetched successfully", addresses));
    }

    @GetMapping("/country/{country}")
    @Operation(summary = "Get addresses by country", description = "Retrieve all addresses in a specific country")
    public ResponseEntity<ApiResponse<List<Address>>> getAddressesByCountry(@PathVariable String country) {
        List<Address> addresses = addressService.findByCountry(country);
        return ResponseEntity.ok(ApiResponse.success("Addresses by country fetched successfully", addresses));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update address", description = "Update an existing address's details")
    public ResponseEntity<ApiResponse<Address>> updateAddress(
        @PathVariable Long id,
        @RequestBody Address address) {
        Address updatedAddress = addressService.update(id, address);
        return ResponseEntity.ok(ApiResponse.success("Address updated successfully", updatedAddress));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete address", description = "Delete an address by their ID")
    public ResponseEntity<ApiResponse<Void>> deleteAddress(@PathVariable Long id) {
        addressService.delete(id);
        return ResponseEntity.ok(ApiResponse.success("Address deleted successfully", null));
    }
}

