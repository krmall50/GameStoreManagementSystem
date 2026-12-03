package com.krmall50.repository;

import java.util.List;

interface Repository<T> {
    T find(long id);
    long save(T entity);
    long remove(T entity);
    long update(T entity);
    List<T> findAll();
}
