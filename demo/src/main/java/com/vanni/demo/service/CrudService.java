package com.vanni.demo;

import org.springframework.data.domain.Page;

public interface CrudService<T> {
    T create(T user);

    T update(Long id, T user);

    T getById(Long id);

    Page<T> getAll(int page, int size);

    void delete(Long id);
}
