package com.library.domains.lending;

import jakarta.persistence.*;

@Entity
@Table(name = "LENDING")
public class LendingEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
}
