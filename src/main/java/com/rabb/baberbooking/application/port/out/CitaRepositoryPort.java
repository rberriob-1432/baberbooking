package com.rabb.barberbooking.application.port.out;
import com.rabb.barberbooking.domain.model.Cita;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface CitaRepositoryPort {

    Cita guardar(Cita cita);

    Optional<Cita> buscarPorId(UUID id);

    List<Cita> buscarTodos();

    void eliminarPorId(UUID id);

    boolean existeCitaActivaPorBarberoYFecha(
            UUID barberoId,
            java.time.LocalDateTime fechaHora
    );
}