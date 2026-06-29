package com.library.domains.user.dtos.mappers;

import com.library.domains.user.UserEntity;
import com.library.domains.user.dtos.UserRequestDto;
import com.library.domains.user.dtos.UserResponseDto;
import com.library.infrastructure.definitions.mappers.GenericDtoMapper;
import org.springframework.stereotype.Component;

@Component
public class UserDtoMapper implements GenericDtoMapper<UserEntity, UserResponseDto, UserRequestDto> {
    @Override
    public UserEntity toEntity(UserRequestDto dto) {
        return UserEntity.builder()
                .name(dto.name())
                .password(dto.password())
                .build();
    }

    @Override
    public UserResponseDto toResponse(UserEntity userEntity) {
        return new UserResponseDto(userEntity.getName());
    }
}
