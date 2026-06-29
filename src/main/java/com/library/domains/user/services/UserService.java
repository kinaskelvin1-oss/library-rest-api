package com.library.domains.user.services;

import com.library.domains.user.UserEntity;
import com.library.domains.user.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;

    public void save(UserEntity entity) {
        userRepository.save(entity);
    }
}
