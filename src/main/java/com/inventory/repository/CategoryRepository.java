package com.inventory.repository;

import com.inventory.model.Category;

import java.util.Optional;

public interface CategoryRepository extends CrudRepository<Category, Long> {
    Optional<Category> findByName(String name);

    boolean existsByName(String name);
}
