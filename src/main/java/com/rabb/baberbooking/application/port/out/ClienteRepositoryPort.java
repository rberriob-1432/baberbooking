package com.rabb.barberbooking.application.port.out;
import com.rabb.barberbooking.domain.model.Cliente;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ClienteRepositoryPort {

    Cliente guardar(Cliente cliente);

    Optional<Cliente> buscarPorId(UUID id);

    List<Cliente> buscarTodos();

    void eliminarPorId(UUID id);
}