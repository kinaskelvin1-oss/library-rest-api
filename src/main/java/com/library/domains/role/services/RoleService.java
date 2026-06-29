package com.library.domains.role.services;

import com.library.domains.role.RoleEntity;
import com.library.domains.role.repository.RoleRepository;
import com.library.infrastructure.exceptions.NoDataFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class RoleService {
    private final RoleRepository roleRepository;

    public RoleEntity getRoleEntityByName(String name) {
        return roleRepository.getRoleEntityByName(name)
                .orElseThrow(() -> new NoDataFoundException("No role found with name: " + name));
    }
}
