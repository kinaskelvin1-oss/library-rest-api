package com.library.domains.auth.controllers;

import com.library.domains.auth.services.AuthService;
import com.library.domains.user.dtos.UserRequestDto;
import com.library.domains.user.services.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthService authService;
    private final UserService userService;

    @PostMapping("/register")
    public void register(@Valid UserRequestDto dto) {

    }

}
