package com.vanni.us.service.impl;

import com.vanni.us.entity.Address;
import com.vanni.us.repository.AddressRepository;
import com.vanni.us.service.AddressService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class AddressServiceImpl implements AddressService {

    private final AddressRepository addressRepository;

    @Override
    public Address create(Address address) {
        log.info("Creating address in city: {}", address.getCity());
        return addressRepository.save(address);
    }

    @Override
    public Address update(Long id, Address address) {
        log.info("Updating address with id: {}", id);
        return addressRepository.findById(id)
            .map(existingAddress -> {
                existingAddress.setStreet(address.getStreet());
                existingAddress.setCity(address.getCity());
                existingAddress.setState(address.getState());
                existingAddress.setCountry(address.getCountry());
                existingAddress.setZipCode(address.getZipCode());
                existingAddress.setLatitude(address.getLatitude());
                existingAddress.setLongitude(address.getLongitude());
                return addressRepository.save(existingAddress);
            })
            .orElseThrow(() -> new RuntimeException("Address not found with id: " + id));
    }

    @Override
    @Transactional(readOnly = true)
    public Address getById(Long id) {
        log.debug("Fetching address by id: {}", id);
        return addressRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Address not found with id: " + id));
    }

    @Override
    @Transactional(readOnly = true)
    public Page<Address> getAll(int page, int size) {
        log.debug("Fetching all addresses with pagination - page: {}, size: {}", page, size);
        return addressRepository.findAll(PageRequest.of(page, size));
    }

    @Override
    public void delete(Long id) {
        log.info("Deleting address with id: {}", id);
        if (!addressRepository.existsById(id)) {
            throw new RuntimeException("Address not found with id: " + id);
        }
        addressRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Address> findByCity(String city) {
        log.debug("Finding addresses by city: {}", city);
        return addressRepository.findByCity(city);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Address> findByCountry(String country) {
        log.debug("Finding addresses by country: {}", country);
        return addressRepository.findByCountry(country);
    }
}

