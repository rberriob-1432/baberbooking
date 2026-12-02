package com.rabb.barberbooking.application.port.in;
import com.rabb.barberbooking.domain.model.Barbero;
import java.util.List;
import java.util.UUID;

public interface BarberoUseCase {

    Barbero registrar(String nombre, String telefono);

    Barbero buscarPorId(UUID id);

    List<Barbero> buscarTodos();

    Barbero actualizar(UUID id, String nombre, String telefono);

    void eliminar(UUID id);
}