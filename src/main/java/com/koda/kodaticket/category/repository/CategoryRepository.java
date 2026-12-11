package com.koda.kodaticket.category.repository;

import java.util.Optional;
import java.util.concurrent.ConcurrentMap;

import com.koda.kodaticket.category.model.Category;

public interface CategoryRepository {
  Optional<Category> findById(long id);

  ConcurrentMap<Long, Category> findAll();

  Category create(Category ticket);

  Optional<Category> update(Category ticket);

  boolean deleteById(long id);
}
