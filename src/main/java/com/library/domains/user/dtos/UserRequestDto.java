package com.library.domains.user.dtos;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record UserRequestDto(@NotNull @Min(3) String name, @NotNull @Email String email, @NotNull @Min(6) String password) {}