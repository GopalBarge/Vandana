package com.vanni.us.service;

import com.vanni.us.dto.UserDTO;
import com.vanni.us.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

public interface UserService extends CrudService<User> {

    Optional<UserDTO> createUser(UserDTO userDTO);
    Optional<User> findByEmail(String email);

    List<User> findByActive(Boolean active);

    Page<User> findByActive(Boolean active, Pageable pageable);

    Page<User> searchUsers(String search, Pageable pageable);

    List<User> findByCompanyId(Long companyId);
}
