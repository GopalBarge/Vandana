package com.vanni.us.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.vanni.us.entity.Address;

import java.util.List;

public interface AddressRepository extends JpaRepository<Address, Long> {
    List<Address> findByCity(String city);

    List<Address> findByCountry(String country);
}
