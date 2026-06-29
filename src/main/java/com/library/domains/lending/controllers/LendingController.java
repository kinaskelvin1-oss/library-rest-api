package com.library.domains.lending.controllers;

import com.library.domains.lending.LendingEntity;
import com.library.domains.lending.dtos.LendingResponseDto;
import com.library.domains.lending.dtos.mappers.LendingDtoMapper;
import com.library.domains.lending.services.LendingService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/lending")
@RequiredArgsConstructor
public class LendingController {
    private final LendingService lendingService;
    private final LendingDtoMapper lendingDtoMapper;

    @PostMapping("/book/{bookTitle}")
    public ResponseEntity<LendingResponseDto> lendBook(@PathVariable String bookTitle) {
        LendingEntity lending = lendingService.lendBook(bookTitle);
        LendingResponseDto lendingResponseDto = lendingDtoMapper.toResponse(lending);

        return ResponseEntity.ok(lendingResponseDto);
    }
}
