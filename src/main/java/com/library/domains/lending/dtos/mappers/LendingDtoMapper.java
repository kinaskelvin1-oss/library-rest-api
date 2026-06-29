package com.library.domains.lending.dtos.mappers;

import com.library.domains.lending.LendingEntity;
import com.library.domains.lending.dtos.LendingRequestDto;
import com.library.domains.lending.dtos.LendingResponseDto;
import com.library.infrastructure.definitions.mappers.GenericDtoMapper;
import org.springframework.stereotype.Component;

@Component
public class LendingDtoMapper implements GenericDtoMapper<LendingEntity, LendingResponseDto, LendingRequestDto> {
    @Override
    public LendingEntity toEntity(LendingRequestDto dto) {
        return null;
    }

    @Override
    public LendingResponseDto toResponse(LendingEntity lendingEntity) {
        return null;
    }
}
