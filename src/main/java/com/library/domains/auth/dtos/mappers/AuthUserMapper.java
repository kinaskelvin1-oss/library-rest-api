package com.library.domains.auth.dtos.mappers;

import com.library.domains.auth.dtos.AuthRegisterRequestDto;
import com.library.domains.user.UserEntity;
import org.springframework.stereotype.Component;

@Component
public class AuthUserMapper {
    public UserEntity toUser(AuthRegisterRequestDto dto) {
        return UserEntity.builder()
                .name(dto.name())
                .email(dto.email())
                .password(dto.password())
                .build();
    }
}
