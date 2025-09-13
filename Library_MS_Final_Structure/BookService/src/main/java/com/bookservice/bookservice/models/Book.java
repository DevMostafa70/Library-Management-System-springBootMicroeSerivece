
package com.bookservice.bookservice.models;
import jakarta.validation.constraints.*;
public record Book(Long id, @NotBlank @Size(min=2,max=120) String title, @NotBlank @Size(min=2,max=60) String author, Integer quantity) {}
