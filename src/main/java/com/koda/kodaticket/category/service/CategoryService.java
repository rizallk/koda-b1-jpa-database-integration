package com.koda.kodaticket.category.service;

import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.ConcurrentMap;

import org.springframework.stereotype.Service;

import com.koda.kodaticket.category.exception.InvalidCategoryRequestException;
import com.koda.kodaticket.category.model.Category;
import com.koda.kodaticket.category.repository.CategoryRepository;
import com.koda.kodaticket.common.aspect.TrackExecutionTime;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CategoryService {
  private final CategoryRepository repository;

  @TrackExecutionTime
  public Optional<Category> findById(long id) {
    validateId(id);
    return repository.findById(id);
  }

  @TrackExecutionTime
  public Category create(Category ticket) {
    Objects.requireNonNull(ticket, "Category tidak boleh null");
    validateCategoryFields(
        ticket.name());

    Category normalizedCategory = new Category(
        ticket.id(),
        normalize(ticket.name()),
        normalize(ticket.description()));

    return repository.create(normalizedCategory);
  }

  @TrackExecutionTime
  public ConcurrentMap<Long, Category> findAll() {
    return repository.findAll();
  }

  @TrackExecutionTime
  public Optional<Category> update(
      long id,
      String name,
      String description) {
    validateId(id);
    validateCategoryFields(name);

    return repository.findById(id).flatMap(existing -> {
      Category replacement = new Category(
          id,
          normalize(name),
          normalize(description));

      return repository.update(replacement);
    });
  }

  @TrackExecutionTime
  public boolean deleteById(long id) {
    validateId(id);
    return repository.deleteById(id);
  }

  // ======== Helper methods
  private void validateCategoryFields(
      String name) {
    if (isBlank(name)) {
      throw new IllegalArgumentException("Nama category wajib diisi");
    }
  }

  private boolean isBlank(String value) {
    return value == null || value.isBlank();
  }

  private String normalize(String value) {
    return value == null ? null : value.strip();
  }

  private void validateId(long id) {
    if (id <= 0) {
      throw new InvalidCategoryRequestException("Category ID <= 0");
    }
  }
}