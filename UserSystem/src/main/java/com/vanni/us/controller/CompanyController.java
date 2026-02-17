package com.vanni.us.controller;

import com.vanni.us.entity.Company;
import com.vanni.us.response.ApiResponse;
import com.vanni.us.service.CompanyService;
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
@RequestMapping("/api/v1/companies")
@RequiredArgsConstructor
@Tag(name = "Company Management", description = "APIs for managing companies")
public class CompanyController {

    private final CompanyService companyService;

    @PostMapping
    @Operation(summary = "Create a new company", description = "Create a new company with provided details")
    public ResponseEntity<ApiResponse<Company>> createCompany(@RequestBody Company company) {
        Company createdCompany = companyService.create(company);
        return ResponseEntity.status(HttpStatus.CREATED)
            .body(ApiResponse.success("Company created successfully", createdCompany));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get company by ID", description = "Fetch a specific company by their ID")
    public ResponseEntity<ApiResponse<Company>> getCompanyById(@PathVariable Long id) {
        Company company = companyService.getById(id);
        return ResponseEntity.ok(ApiResponse.success("Company fetched successfully", company));
    }

    @GetMapping
    @Operation(summary = "Get all companies with pagination", description = "Retrieve all companies with pagination and sorting support")
    public ResponseEntity<ApiResponse<Page<Company>>> getAllCompanies(
        @PageableDefault(size = 20, page = 0, sort = "id", direction = Sort.Direction.DESC)
        Pageable pageable) {
        Page<Company> companies = companyService.getAll(pageable.getPageNumber(), pageable.getPageSize());
        return ResponseEntity.ok(ApiResponse.success("Companies fetched successfully", companies));
    }

    @GetMapping("/by-name")
    @Operation(summary = "Get company by name", description = "Fetch a company by their name")
    public ResponseEntity<ApiResponse<Company>> getCompanyByName(@RequestParam String name) {
        return companyService.findByName(name)
            .map(company -> ResponseEntity.ok(ApiResponse.success("Company fetched successfully", company)))
            .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/industry/{industry}")
    @Operation(summary = "Get companies by industry", description = "Retrieve all companies in a specific industry")
    public ResponseEntity<ApiResponse<List<Company>>> getCompaniesByIndustry(@PathVariable String industry) {
        List<Company> companies = companyService.findByIndustry(industry);
        return ResponseEntity.ok(ApiResponse.success("Companies by industry fetched successfully", companies));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update company", description = "Update an existing company's details")
    public ResponseEntity<ApiResponse<Company>> updateCompany(
        @PathVariable Long id,
        @RequestBody Company company) {
        Company updatedCompany = companyService.update(id, company);
        return ResponseEntity.ok(ApiResponse.success("Company updated successfully", updatedCompany));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete company", description = "Delete a company by their ID")
    public ResponseEntity<ApiResponse<Void>> deleteCompany(@PathVariable Long id) {
        companyService.delete(id);
        return ResponseEntity.ok(ApiResponse.success("Company deleted successfully", null));
    }
}

