package com.inventory.repository.impl;

import com.inventory.model.Category;
import com.inventory.repository.CategoryRepository;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class InMemoryCategoryRepository implements CategoryRepository {
    private final Map<Long, Category> categories =
            new LinkedHashMap<>();

    private long nextId = 1L;

    private void validateId(Long id) {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("Category ID must be positive");
        }
    }

    @Override
    public Optional<Category> findByName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Category name is null or empty");
        }
        return categories.values().stream().filter(c -> c.getName().equalsIgnoreCase(name)).findFirst();
    }

    @Override
    public boolean existsByName(String name) {
        return findByName(name).isPresent();
    }

    @Override
    public Category save(Category category) {

        if (category == null) {
            throw new IllegalArgumentException("Category cannot be null");
        }

        if (category.getId() == null) {
            category.setId(nextId++);
        } else if (!categories.containsKey(category.getId())) {
            throw new IllegalArgumentException("Category ID does not exist");
        }

        categories.put(category.getId(), category);

        return category;
    }

    @Override
    public Optional<Category> findById(Long id) {
        validateId(id);
        return Optional.ofNullable(categories.get(id));
    }

    @Override
    public List<Category> findAll() {
        return new ArrayList<>(categories.values());
    }

    @Override
    public boolean existsById(Long id) {
        validateId(id);
        return categories.containsKey(id);
    }

    @Override
    public void deleteById(Long id) {
        validateId(id);
        categories.remove(id);
    }

    @Override
    public long count() {
        return categories.size();
    }
}
