package com.vanni.us.service.impl;

import com.vanni.us.entity.Company;
import com.vanni.us.repository.CompanyRepository;
import com.vanni.us.service.CompanyService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class CompanyServiceImpl implements CompanyService {

    private final CompanyRepository companyRepository;

    @Override
    public Company create(Company company) {
        log.info("Creating company: {}", company.getName());
        return companyRepository.save(company);
    }

    @Override
    public Company update(Long id, Company company) {
        log.info("Updating company with id: {}", id);
        return companyRepository.findById(id)
            .map(existingCompany -> {
                existingCompany.setName(company.getName());
                existingCompany.setIndustry(company.getIndustry());
                existingCompany.setRegistrationNumber(company.getRegistrationNumber());
                existingCompany.setWebsite(company.getWebsite());
                existingCompany.setEmployeeCount(company.getEmployeeCount());
                return companyRepository.save(existingCompany);
            })
            .orElseThrow(() -> new RuntimeException("Company not found with id: " + id));
    }

    @Override
    @Transactional(readOnly = true)
    public Company getById(Long id) {
        log.debug("Fetching company by id: {}", id);
        return companyRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Company not found with id: " + id));
    }

    @Override
    @Transactional(readOnly = true)
    public Page<Company> getAll(int page, int size) {
        log.debug("Fetching all companies with pagination - page: {}, size: {}", page, size);
        return companyRepository.findAll(PageRequest.of(page, size));
    }

    @Override
    public void delete(Long id) {
        log.info("Deleting company with id: {}", id);
        if (!companyRepository.existsById(id)) {
            throw new RuntimeException("Company not found with id: " + id);
        }
        companyRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Company> findByName(String name) {
        log.debug("Finding company by name: {}", name);
        return companyRepository.findByName(name);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Company> findByIndustry(String industry) {
        log.debug("Finding companies by industry: {}", industry);
        return companyRepository.findByIndustry(industry);
    }
}

