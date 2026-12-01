package com.rabb.barberbooking.application.service;

import com.rabb.barberbooking.application.exception.ResourceNotFoundException;
import com.rabb.barberbooking.application.port.in.BarberoUseCase;
import com.rabb.barberbooking.application.port.out.BarberoRepositoryPort;
import com.rabb.barberbooking.domain.model.Barbero;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

public class BarberoService implements BarberoUseCase {

    private final BarberoRepositoryPort barberoRepository;

    public BarberoService(BarberoRepositoryPort barberoRepository) {
        this.barberoRepository = Objects.requireNonNull(barberoRepository);
    }

    @Override
    public Barbero registrar(String nombre, String telefono) {
        Barbero barbero = new Barbero(
                UUID.randomUUID(),
                nombre,
                telefono
        );

        return barberoRepository.guardar(barbero);
    }

    @Override
    public Barbero buscarPorId(UUID id) {
        Objects.requireNonNull(id, "El ID del barbero es obligatorio");

        return barberoRepository.buscarPorId(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Barbero no encontrado: " + id
                ));
    }

    @Override
    public List<Barbero> buscarTodos() {
        return barberoRepository.buscarTodos();
    }

    @Override
    public Barbero actualizar(UUID id, String nombre, String telefono) {
        Barbero barbero = buscarPorId(id);

        barbero.actualizarDatos(nombre, telefono);

        return barberoRepository.guardar(barbero);
    }

    @Override
    public void eliminar(UUID id) {
        buscarPorId(id);
        barberoRepository.eliminarPorId(id);
    }
}