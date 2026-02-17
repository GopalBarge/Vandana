package com.vanni.us.service;

import com.vanni.us.entity.Order;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.time.LocalDateTime;
import java.util.List;

public interface OrderService extends CrudService<Order> {
    List<Order> findByUserId(Long userId);

    Page<Order> findByUserId(Long userId, Pageable pageable);

    List<Order> findByStatus(String status);

    Page<Order> findByStatus(String status, Pageable pageable);

    List<Order> findByDateRange(LocalDateTime startDate, LocalDateTime endDate);

    List<Order> findByUserAndStatus(Long userId, String status);
}

