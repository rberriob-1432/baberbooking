package com.rabb.barberbooking.application.service;

import com.rabb.barberbooking.application.exception.ResourceNotFoundException;
import com.rabb.barberbooking.application.port.in.ClienteUseCase;
import com.rabb.barberbooking.application.port.out.ClienteRepositoryPort;
import com.rabb.barberbooking.domain.model.Cliente;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

public class ClienteService implements ClienteUseCase {

    private final ClienteRepositoryPort clienteRepository;

    public ClienteService(ClienteRepositoryPort clienteRepository) {
        this.clienteRepository = Objects.requireNonNull(clienteRepository);
    }

    @Override
    public Cliente registrar(String nombre, String telefono, String email) {
        Cliente cliente = new Cliente(
                UUID.randomUUID(),
                nombre,
                telefono,
                email
        );

        return clienteRepository.guardar(cliente);
    }

    @Override
    public Cliente buscarPorId(UUID id) {
        Objects.requireNonNull(id, "El ID del cliente es obligatorio");

        return clienteRepository.buscarPorId(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Cliente no encontrado: " + id
                ));
    }

    @Override
    public List<Cliente> buscarTodos() {
        return clienteRepository.buscarTodos();
    }

    @Override
    public Cliente actualizar(
            UUID id,
            String nombre,
            String telefono,
            String email
    ) {
        Cliente cliente = buscarPorId(id);
        cliente.actualizarDatos(nombre, telefono, email);

        return clienteRepository.guardar(cliente);
    }

    @Override
    public void eliminar(UUID id) {
        buscarPorId(id);
        clienteRepository.eliminarPorId(id);
    }
}