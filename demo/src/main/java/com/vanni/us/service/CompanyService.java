package com.vanni.us.service;

import com.vanni.us.entity.Company;

import java.util.List;
import java.util.Optional;

public interface CompanyService extends CrudService<Company> {
    Optional<Company> findByName(String name);

    List<Company> findByIndustry(String industry);
}

