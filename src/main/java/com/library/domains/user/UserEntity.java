package com.library.domains.user;

import com.library.domains.role.RoleEntity;
import com.library.domains.role.enums.UserRoleEnum;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "USERS")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String password;

    @ManyToOne
    @JoinColumn(name = "ROLE_ID")
    private RoleEntity role;

    @Column(name = "DT_RECORD")
    private LocalDateTime dtRecord;

    public UserRoleEnum getRole() {
        if (this.role == null) return null;

        return UserRoleEnum.valueOf(this.role.getName());
    }
}
