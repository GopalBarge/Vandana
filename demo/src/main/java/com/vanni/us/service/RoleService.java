package com.vanni.us.service;

import com.vanni.us.entity.Role;

import java.util.Optional;

public interface RoleService extends CrudService<Role> {
    Optional<Role> findByName(String name);
}

