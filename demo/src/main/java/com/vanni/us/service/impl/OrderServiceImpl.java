package com.vanni.us.service.impl;

import com.vanni.us.entity.Order;
import com.vanni.us.repository.OrderRepository;
import com.vanni.us.service.OrderService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;

    @Override
    public Order create(Order order) {
        log.info("Creating order: {}", order.getOrderNumber());
        return orderRepository.save(order);
    }

    @Override
    public Order update(Long id, Order order) {
        log.info("Updating order with id: {}", id);
        return orderRepository.findById(id)
            .map(existingOrder -> {
                existingOrder.setOrderNumber(order.getOrderNumber());
                existingOrder.setAmount(order.getAmount());
                existingOrder.setOrderDate(order.getOrderDate());
                existingOrder.setStatus(order.getStatus());
                return orderRepository.save(existingOrder);
            })
            .orElseThrow(() -> new RuntimeException("Order not found with id: " + id));
    }

    @Override
    @Transactional(readOnly = true)
    public Order getById(Long id) {
        log.debug("Fetching order by id: {}", id);
        return orderRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Order not found with id: " + id));
    }

    @Override
    @Transactional(readOnly = true)
    public Page<Order> getAll(int page, int size) {
        log.debug("Fetching all orders with pagination - page: {}, size: {}", page, size);
        return orderRepository.findAll(PageRequest.of(page, size));
    }

    @Override
    public void delete(Long id) {
        log.info("Deleting order with id: {}", id);
        if (!orderRepository.existsById(id)) {
            throw new RuntimeException("Order not found with id: " + id);
        }
        orderRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Order> findByUserId(Long userId) {
        log.debug("Finding orders by user id: {}", userId);
        return orderRepository.findByUserId(userId);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<Order> findByUserId(Long userId, Pageable pageable) {
        log.debug("Finding orders by user id with pagination: {}", userId);
        return orderRepository.findByUserId(userId, pageable);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Order> findByStatus(String status) {
        log.debug("Finding orders by status: {}", status);
        return orderRepository.findByStatus(status);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<Order> findByStatus(String status, Pageable pageable) {
        log.debug("Finding orders by status with pagination: {}", status);
        return orderRepository.findByStatus(status, pageable);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Order> findByDateRange(LocalDateTime startDate, LocalDateTime endDate) {
        log.debug("Finding orders by date range: {} to {}", startDate, endDate);
        return orderRepository.findByDateRange(startDate, endDate);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Order> findByUserAndStatus(Long userId, String status) {
        log.debug("Finding orders by user id: {} and status: {}", userId, status);
        return orderRepository.findByUserAndStatus(userId, status);
    }
}

