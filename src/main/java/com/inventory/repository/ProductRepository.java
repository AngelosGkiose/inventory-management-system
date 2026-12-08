package com.inventory.repository;

import com.inventory.model.Product;

import java.util.List;
import java.util.Optional;

public interface ProductRepository extends CrudRepository<Product, Long> {
    Optional<Product> findBySku(String sku);

    boolean existsBySku(String sku);

    List<Product> findByNameContaining(String name);

    List<Product> findByCategoryId(Long categoryId);

    List<Product> findByActive(boolean active);

    boolean existsByCategoryId(Long categoryId);

}
