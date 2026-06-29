package com.library.domains.user.services;

import com.library.domains.user.UserEntity;
import com.library.domains.user.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;

    public void save(UserEntity entity) {
        entity.setDtRecord(LocalDateTime.now());
        userRepository.save(entity);
    }

    public UserDetails findByEmail(String email) {
        return userRepository.findByEmail(email);
    }
}
