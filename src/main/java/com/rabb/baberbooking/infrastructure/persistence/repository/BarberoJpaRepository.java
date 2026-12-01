package com.rabb.barberbooking.infrastructure.persistence.repository;
import com.rabb.barberbooking.infrastructure.persistence.entity.BarberoEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface BarberoJpaRepository extends JpaRepository<BarberoEntity, UUID> {
}