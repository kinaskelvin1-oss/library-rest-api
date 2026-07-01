package com.library.domains.auth.services;

import com.library.domains.auth.dtos.AuthLoginRequestDto;
import com.library.domains.role.services.RoleService;
import com.library.domains.user.UserEntity;
import com.library.domains.user.services.UserService;
import com.library.infrastructure.security.TokenService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Lazy;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Service
@RequiredArgsConstructor
public class AuthService implements UserDetailsService {
    private final RoleService roleService;
    private final UserService userService;
    private final TokenService tokenService;

    private final PasswordEncoder passwordEncoder;

    @Autowired
    @Lazy
    private AuthenticationManager authenticationManager;

    @Value("${api.security.password.pepper}")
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

        return passwordEncoder.encode(passwordWithPepper);
    }

    public boolean registerUser(UserEntity entity) {
        if (userService.findByEmail(entity.getEmail()) != null) return false;

        if (validateUser(entity)) {
            entity.setRole(roleService.getRoleEntityByName("CUSTOMER"));

            entity.setPassword(hashPassword(entity.getPassword()));

            userService.save(entity);
        }

        return true;
    }

    public String loginUser(AuthLoginRequestDto dto) {
        var usernamePassword = new UsernamePasswordAuthenticationToken(dto.email(), dto.password() + this.pepper);
        var auth = this.authenticationManager.authenticate(usernamePassword);

        return tokenService.generateToken((UserEntity) auth.getPrincipal());
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return userService.findByEmail(username);
    }
}
