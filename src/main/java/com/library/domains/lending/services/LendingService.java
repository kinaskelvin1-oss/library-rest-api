package com.library.domains.lending.services;

import com.library.domains.lending.LendingEntity;
import org.springframework.stereotype.Service;

@Service
public class LendingService {
    public LendingEntity lendBook(String bookName) {
        return new LendingEntity();
    }
}
