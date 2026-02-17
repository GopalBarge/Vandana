package com.vanni.us.service;

import org.springframework.data.domain.Page;

/**
 * Generic CRUD Service Interface
 * Provides basic CRUD operations for all entities
 * @param <T> Entity type
 */
public interface CrudService<T> {
    /**
     * Create a new entity
     */
    T create(T entity);

    /**
     * Update an existing entity
     */
    T update(Long id, T entity);

    /**
     * Get entity by ID
     */
    T getById(Long id);

    /**
     * Get all entities with pagination
     */
    Page<T> getAll(int page, int size);

    /**
     * Delete entity by ID
     */
    void delete(Long id);
}
