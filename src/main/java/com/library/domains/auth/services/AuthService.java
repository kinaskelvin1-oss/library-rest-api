package com.library.domains.auth.services;

import com.library.domains.role.repository.RoleRepository;
import com.library.domains.role.services.RoleService;
import com.library.domains.user.UserEntity;
import com.library.domains.user.dtos.UserRequestDto;
import com.library.domains.user.repositories.UserRepository;
import com.library.domains.user.services.UserService;
import de.mkammerer.argon2.Argon2;
import de.mkammerer.argon2.Argon2Factory;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final RoleService roleService;
    private final UserService userService;

    @Value("${api.security.token.hashPepper}")
    private String pepper;

    private boolean validateUsername(String username) {
        return username.trim().length() > 3;
    }

    private boolean validatePassword(String password) {
        if (password == null) return false;

        Pattern pattern = Pattern.compile("^[a-zA-Z0-9\\p{Punct}]{6,}$");
        Matcher matcher = pattern.matcher(password);

        return matcher.matches();
    }

    private boolean validateUser(UserEntity entity) {
        return validateUsername(entity.getName()) &&
                validatePassword(entity.getPassword());
    }

    private String hashPassword(String password) {
        String passwordWithPepper = password + this.pepper;

        // Number of iterations used to generate hash
        final int ITERATIONS = 10;
        // Memory used to generate hash (64 MB)
        final int MEMORY = 65536;
        // Number of threads used to generate hash
        final int PARALLELISM = 2;

        Argon2 argon2 = Argon2Factory.create(Argon2Factory.Argon2Types.ARGON2id);
        char[] passwordChars = passwordWithPepper.toCharArray();

        try {
            return argon2.hash(ITERATIONS, MEMORY, PARALLELISM, passwordChars);
        } finally {
            argon2.wipeArray(passwordChars);
        }
    }

    public void registerUser(UserEntity entity) {
        if (validateUser(entity)) {
            entity.setRole(roleService.getRoleEntityByName("CUSTOMER"));

            entity.setPassword(hashPassword(entity.getPassword()));

            userService.save(entity);
        }
    }

    public
}
