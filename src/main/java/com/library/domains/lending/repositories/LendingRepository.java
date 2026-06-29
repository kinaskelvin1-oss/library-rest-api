package com.library.domains.lending.repositories;

import com.library.domains.lending.LendingEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LendingRepository extends JpaRepository<LendingEntity, Long> {}