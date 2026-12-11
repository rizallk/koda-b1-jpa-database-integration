package com.koda.kodaticket.category.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

public record Category(
    @Positive(message = "Id harus positif") Long id,

    @NotBlank(message = "Nama kategori wajib diisi") String name,

    String description) {
  public Category(String name, String description) {
    this(null, name, description);
  }
};
