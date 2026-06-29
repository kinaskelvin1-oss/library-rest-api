package com.library.domains.auth.dtos;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record AuthRegisterRequestDto(@NotNull @Min(3) String name, @NotNull @Email String email, @NotNull @Min(6) String password) {}