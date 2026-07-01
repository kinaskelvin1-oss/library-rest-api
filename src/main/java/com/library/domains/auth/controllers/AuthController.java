package com.library.domains.auth.controllers;

import com.library.domains.auth.dtos.AuthLoginRequestDto;
import com.library.domains.auth.dtos.AuthLoginResponseDto;
import com.library.domains.auth.dtos.AuthRegisterRequestDto;
import com.library.domains.auth.dtos.mappers.AuthUserMapper;
import com.library.domains.auth.services.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthService authService;
    private final AuthUserMapper authUserMapper;


    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody @Valid AuthRegisterRequestDto dto) {
        if (authService.registerUser(authUserMapper.toUser(dto)))
            return ResponseEntity.ok("User created successfully.");
        else
            return ResponseEntity.badRequest().build();
    }

    @PostMapping("/login")
    public ResponseEntity<AuthLoginResponseDto> login(@RequestBody @Valid AuthLoginRequestDto dto) {
        var token = authService.loginUser(dto);
        return ResponseEntity.ok(new AuthLoginResponseDto(token));
    }

}
