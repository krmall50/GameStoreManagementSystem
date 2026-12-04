package com.krmall50.repository;

import java.util.List;

interface Repository<T> {
    T find(long id);
    Long save(T entity);
    Long remove(T entity);
    Long update(T entity);
    List<T> findAll();
}
