package com.rabb.barberbooking.infrastructure.persistence.repository;
import com.rabb.barberbooking.domain.enums.EstadoCita;
import com.rabb.barberbooking.infrastructure.persistence.entity.CitaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.UUID;

public interface CitaJpaRepository extends JpaRepository<CitaEntity, UUID> {

    boolean existsByBarberoIdAndFechaHoraAndEstado(
            UUID barberoId,
            LocalDateTime fechaHora,
            EstadoCita estado
    );
}