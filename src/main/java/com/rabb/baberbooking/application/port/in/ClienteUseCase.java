package com.rabb.barberbooking.application.port.in;
import com.rabb.barberbooking.domain.model.Cliente;

import java.util.List;
import java.util.UUID;

public interface ClienteUseCase {

    Cliente registrar(String nombre, String telefono, String email);

    Cliente buscarPorId(UUID id);

    List<Cliente> buscarTodos();

    Cliente actualizar(UUID id, String nombre, String telefono, String email);

    void eliminar(UUID id);
}