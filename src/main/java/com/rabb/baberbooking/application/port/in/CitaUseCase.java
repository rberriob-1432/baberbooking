package com.rabb.barberbooking.application.port.in;
import com.rabb.barberbooking.domain.model.Cita;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public interface CitaUseCase {

    Cita registrar(UUID clienteId, UUID barberoId, LocalDateTime fechaHora);

    Cita buscarPorId(UUID id);

    List<Cita> buscarTodos();

    Cita reprogramar(UUID id, LocalDateTime nuevaFechaHora);

    Cita cancelar(UUID id);

    Cita completar(UUID id);

    void eliminar(UUID id);
}