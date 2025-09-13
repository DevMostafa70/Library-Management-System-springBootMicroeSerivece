
package com.userservice.userservice.models;
import jakarta.validation.constraints.*;
public record User(Long id, @NotBlank @Size(min=2,max=60) String name, @Email String email, @NotNull Role role, @NotNull Status status) {}
