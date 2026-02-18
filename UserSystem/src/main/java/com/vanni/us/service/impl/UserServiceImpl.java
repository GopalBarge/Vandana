package com.vanni.us.service.impl;

import com.vanni.us.dto.UserDTO;
import com.vanni.us.entity.User;
import com.vanni.us.repository.UserRepository;
import com.vanni.us.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.vanni.us.mapper.UserMapper;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    @Override
    public Optional<UserDTO> createUser(UserDTO userDTO) {
        log.info("Creating user with email: {}", userDTO.getEmail());
         User user = userMapper.toEntity(userDTO);
        User saverUser=userRepository.save(user);
        UserDTO result=userMapper.toDTO(saverUser) ;
        return Optional.of(result);
    }

    @Override
    public User create(User user) {
        log.info("Creating user with email: {}", user.getEmail());
        return userRepository.save(user);
    }

    @Override
    public User update(Long id, User user) {
        log.info("Updating user with id: {}", id);
        return userRepository.findById(id)
            .map(existingUser -> {
                existingUser.setFirstName(user.getFirstName());
                existingUser.setLastName(user.getLastName());
                existingUser.setEmail(user.getEmail());
                existingUser.setAge(user.getAge());
                existingUser.setActive(user.getActive());
                existingUser.setGender(user.getGender());
                return userRepository.save(existingUser);
            })
            .orElseThrow(() -> new RuntimeException("User not found with id: " + id));
    }

    @Override
    @Transactional(readOnly = true)
    public User getById(Long id) {
        log.debug("Fetching user by id: {}", id);
        return userRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("User not found with id: " + id));
    }

    @Override
    @Transactional(readOnly = true)
    public Page<User> getAll(int page, int size) {
        log.debug("Fetching all users with pagination - page: {}, size: {}", page, size);
        return userRepository.findAll(PageRequest.of(page, size));
    }

    @Override
    public void delete(Long id) {
        log.info("Deleting user with id: {}", id);
        if (!userRepository.existsById(id)) {
            throw new RuntimeException("User not found with id: " + id);
        }
        userRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<User> findByEmail(String email) {
        log.debug("Finding user by email: {}", email);
        return userRepository.findByEmail(email);
    }

    @Override
    @Transactional(readOnly = true)
    public List<User> findByActive(Boolean active) {
        log.debug("Finding users by active status: {}", active);
        return userRepository.findByActive(active);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<User> findByActive(Boolean active, Pageable pageable) {
        log.debug("Finding users by active status with pagination: {}", active);
        return userRepository.findByActive(active, pageable);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<User> searchUsers(String search, Pageable pageable) {
        log.debug("Searching users with keyword: {}", search);
        return userRepository.searchUsers(search, pageable);
    }

    @Override
    @Transactional(readOnly = true)
    public List<User> findByCompanyId(Long companyId) {
        log.debug("Finding users by company id: {}", companyId);
        return userRepository.findByCompanyId(companyId);
    }
}

