package com.vanni.us.service.impl;

import com.vanni.us.entity.Role;
import com.vanni.us.repository.RoleRepository;
import com.vanni.us.service.RoleService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class RoleServiceImpl implements RoleService {

    private final RoleRepository roleRepository;

    @Override
    public Role create(Role role) {
        log.info("Creating role: {}", role.getName());
        return roleRepository.save(role);
    }

    @Override
    public Role update(Long id, Role role) {
        log.info("Updating role with id: {}", id);
        return roleRepository.findById(id)
            .map(existingRole -> {
                existingRole.setName(role.getName());
                existingRole.setDescription(role.getDescription());
                return roleRepository.save(existingRole);
            })
            .orElseThrow(() -> new RuntimeException("Role not found with id: " + id));
    }

    @Override
    @Transactional(readOnly = true)
    public Role getById(Long id) {
        log.debug("Fetching role by id: {}", id);
        return roleRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Role not found with id: " + id));
    }

    @Override
    @Transactional(readOnly = true)
    public Page<Role> getAll(int page, int size) {
        log.debug("Fetching all roles with pagination - page: {}, size: {}", page, size);
        return roleRepository.findAll(PageRequest.of(page, size));
    }

    @Override
    public void delete(Long id) {
        log.info("Deleting role with id: {}", id);
        if (!roleRepository.existsById(id)) {
            throw new RuntimeException("Role not found with id: " + id);
        }
        roleRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Role> findByName(String name) {
        log.debug("Finding role by name: {}", name);
        return roleRepository.findByName(name);
    }
}

