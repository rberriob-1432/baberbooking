package com.rabb.barberbooking.application.port.out;
import com.rabb.barberbooking.domain.model.Barbero;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface BarberoRepositoryPort {

    Barbero guardar(Barbero barbero);

    Optional<Barbero> buscarPorId(UUID id);

    List<Barbero> buscarTodos();

    void eliminarPorId(UUID id);
}