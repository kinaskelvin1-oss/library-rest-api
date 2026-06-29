package com.library.domains.user.controllers;

import com.library.domains.user.UserEntity;
import com.library.domains.user.dtos.UserResponseDto;
import com.library.domains.user.dtos.mappers.UserDtoMapper;
import com.library.domains.user.services.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;
    private final UserDtoMapper userDtoMapper;


}
