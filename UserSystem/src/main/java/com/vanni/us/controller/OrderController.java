package com.vanni.us.controller;

import com.vanni.us.entity.Order;
import com.vanni.us.response.ApiResponse;
import com.vanni.us.service.OrderService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/v1/orders")
@RequiredArgsConstructor
@Tag(name = "Order Management", description = "APIs for managing orders")
public class OrderController {

    private final OrderService orderService;

    @PostMapping
    @Operation(summary = "Create a new order", description = "Create a new order with provided details")
    public ResponseEntity<ApiResponse<Order>> createOrder(@RequestBody Order order) {
        Order createdOrder = orderService.create(order);
        return ResponseEntity.status(HttpStatus.CREATED)
            .body(ApiResponse.success("Order created successfully", createdOrder));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get order by ID", description = "Fetch a specific order by their ID")
    public ResponseEntity<ApiResponse<Order>> getOrderById(@PathVariable Long id) {
        Order order = orderService.getById(id);
        return ResponseEntity.ok(ApiResponse.success("Order fetched successfully", order));
    }

    @GetMapping
    @Operation(summary = "Get all orders with pagination", description = "Retrieve all orders with pagination and sorting support")
    public ResponseEntity<ApiResponse<Page<Order>>> getAllOrders(
        @PageableDefault(size = 20, page = 0, sort = "orderDate", direction = Sort.Direction.DESC)
        Pageable pageable) {
        Page<Order> orders = orderService.getAll(pageable.getPageNumber(), pageable.getPageSize());
        return ResponseEntity.ok(ApiResponse.success("Orders fetched successfully", orders));
    }

    @GetMapping("/user/{userId}")
    @Operation(summary = "Get orders by user ID", description = "Retrieve all orders for a specific user")
    public ResponseEntity<ApiResponse<Page<Order>>> getOrdersByUserId(
        @PathVariable Long userId,
        @PageableDefault(size = 20, page = 0, sort = "orderDate", direction = Sort.Direction.DESC)
        Pageable pageable) {
        Page<Order> orders = orderService.findByUserId(userId, pageable);
        return ResponseEntity.ok(ApiResponse.success("User orders fetched successfully", orders));
    }

    @GetMapping("/status/{status}")
    @Operation(summary = "Get orders by status", description = "Retrieve all orders with a specific status")
    public ResponseEntity<ApiResponse<Page<Order>>> getOrdersByStatus(
        @PathVariable String status,
        @PageableDefault(size = 20, page = 0, sort = "orderDate", direction = Sort.Direction.DESC)
        Pageable pageable) {
        Page<Order> orders = orderService.findByStatus(status, pageable);
        return ResponseEntity.ok(ApiResponse.success("Status orders fetched successfully", orders));
    }

    @GetMapping("/date-range")
    @Operation(summary = "Get orders by date range", description = "Retrieve orders between two dates")
    public ResponseEntity<ApiResponse<List<Order>>> getOrdersByDateRange(
        @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime startDate,
        @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime endDate) {
        List<Order> orders = orderService.findByDateRange(startDate, endDate);
        return ResponseEntity.ok(ApiResponse.success("Orders by date range fetched successfully", orders));
    }

    @GetMapping("/user/{userId}/status/{status}")
    @Operation(summary = "Get orders by user and status", description = "Retrieve orders for a user with specific status")
    public ResponseEntity<ApiResponse<List<Order>>> getOrdersByUserAndStatus(
        @PathVariable Long userId,
        @PathVariable String status) {
        List<Order> orders = orderService.findByUserAndStatus(userId, status);
        return ResponseEntity.ok(ApiResponse.success("Orders by user and status fetched successfully", orders));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update order", description = "Update an existing order's details")
    public ResponseEntity<ApiResponse<Order>> updateOrder(
        @PathVariable Long id,
        @RequestBody Order order) {
        Order updatedOrder = orderService.update(id, order);
        return ResponseEntity.ok(ApiResponse.success("Order updated successfully", updatedOrder));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete order", description = "Delete an order by their ID")
    public ResponseEntity<ApiResponse<Void>> deleteOrder(@PathVariable Long id) {
        orderService.delete(id);
        return ResponseEntity.ok(ApiResponse.success("Order deleted successfully", null));
    }
}

