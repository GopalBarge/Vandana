package com.vanni.us.service;

import com.vanni.us.entity.Address;

import java.util.List;

public interface AddressService extends CrudService<Address> {
    List<Address> findByCity(String city);

    List<Address> findByCountry(String country);
}

