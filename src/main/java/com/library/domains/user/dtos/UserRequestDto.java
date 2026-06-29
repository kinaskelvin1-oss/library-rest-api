package com.library.domains.user.dtos;

import jakarta.validation.constraints.NotNull;

public record UserRequestDto(@NotNull String name,@NotNull String password) {
}
