package com.vanni.us.controller;

import com.vanni.us.dto.AddressDTO;
import com.vanni.us.entity.Address;
import com.vanni.us.mapper.AddressMapper;
import com.vanni.us.response.ApiResponse;
import com.vanni.us.service.AddressService;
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
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1/addresses")
@RequiredArgsConstructor
@Tag(name = "Address Management", description = "APIs for managing addresses")
@Slf4j
public class AddressController {

    private final AddressService addressService;
    private final AddressMapper addressMapper;

    @PostMapping
    @Operation(summary = "Create a new address", description = "Create a new address with provided details")
    public ResponseEntity<ApiResponse<AddressDTO>> createAddress(@RequestBody Address address) {
        log.info("Creating new address for city: {}", address.getCity());
        Address createdAddress = addressService.create(address);
        return ResponseEntity.status(HttpStatus.CREATED)
            .body(ApiResponse.success("Address created successfully", addressMapper.toDTO(createdAddress)));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get address by ID", description = "Fetch a specific address by their ID")
    public ResponseEntity<ApiResponse<AddressDTO>> getAddressById(@PathVariable Long id) {
        log.info("Fetching address with ID: {}", id);
        Address address = addressService.getById(id);
        return ResponseEntity.ok(ApiResponse.success("Address fetched successfully", addressMapper.toDTO(address)));
    }

    @GetMapping
    @Operation(summary = "Get all addresses with pagination", description = "Retrieve all addresses with pagination and sorting support")
    public ResponseEntity<ApiResponse<Page<AddressDTO>>> getAllAddresses(
        @PageableDefault(size = 20, page = 0, sort = "id", direction = Sort.Direction.DESC)
        Pageable pageable) {
        log.info("Fetching all addresses with pagination: page={}, size={}", pageable.getPageNumber(), pageable.getPageSize());
        Page<Address> addresses = addressService.getAll(pageable.getPageNumber(), pageable.getPageSize());
        Page<AddressDTO> addressDTOs = addresses.map(addressMapper::toDTO);
        return ResponseEntity.ok(ApiResponse.success("Addresses fetched successfully", addressDTOs));
    }


    @GetMapping("/city/{city}")
    @Operation(summary = "Get addresses by city", description = "Retrieve all addresses in a specific city")
    public ResponseEntity<ApiResponse<List<AddressDTO>>> getAddressesByCity(@PathVariable String city) {
        log.info("Fetching addresses for city: {}", city);
        List<Address> addresses = addressService.findByCity(city);
        List<AddressDTO> addressDTOs = addresses.stream()
            .map(addressMapper::toDTO)
            .collect(Collectors.toList());
        return ResponseEntity.ok(ApiResponse.success("Addresses by city fetched successfully", addressDTOs));
    }

    @GetMapping("/country/{country}")
    @Operation(summary = "Get addresses by country", description = "Retrieve all addresses in a specific country")
    public ResponseEntity<ApiResponse<List<AddressDTO>>> getAddressesByCountry(@PathVariable String country) {
        log.info("Fetching addresses for country: {}", country);
        List<Address> addresses = addressService.findByCountry(country);
        List<AddressDTO> addressDTOs = addresses.stream()
            .map(addressMapper::toDTO)
            .collect(Collectors.toList());
        return ResponseEntity.ok(ApiResponse.success("Addresses by country fetched successfully", addressDTOs));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update address", description = "Update an existing address's details")
    public ResponseEntity<ApiResponse<AddressDTO>> updateAddress(
        @PathVariable Long id,
        @RequestBody Address address) {
        log.info("Updating address with ID: {}", id);
        Address updatedAddress = addressService.update(id, address);
        return ResponseEntity.ok(ApiResponse.success("Address updated successfully", addressMapper.toDTO(updatedAddress)));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete address", description = "Delete an address by their ID")
    public ResponseEntity<ApiResponse<Void>> deleteAddress(@PathVariable Long id) {
        log.info("Deleting address with ID: {}", id);
        addressService.delete(id);
        return ResponseEntity.ok(ApiResponse.success("Address deleted successfully", null));
    }
}

