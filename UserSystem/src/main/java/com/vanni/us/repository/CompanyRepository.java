package com.vanni.us.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import com.vanni.us.entity.Company;

import java.util.Optional;

public interface CompanyRepository extends JpaRepository<Company, Long> {
    Optional<Company> findByName(String name);

    @Query("SELECT c FROM Company c WHERE c.industry = :industry")
    java.util.List<Company> findByIndustry(@Param("industry") String industry);
}
