package com.rabb.barberbooking.application.service;

import com.rabb.barberbooking.application.exception.BusinessConflictException;
import com.rabb.barberbooking.application.exception.ResourceNotFoundException;
import com.rabb.barberbooking.application.port.in.CitaUseCase;
import com.rabb.barberbooking.application.port.out.BarberoRepositoryPort;
import com.rabb.barberbooking.application.port.out.CitaRepositoryPort;
import com.rabb.barberbooking.application.port.out.ClienteRepositoryPort;
import com.rabb.barberbooking.domain.model.Cita;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

public class CitaService implements CitaUseCase {

    private final CitaRepositoryPort citaRepository;
    private final ClienteRepositoryPort clienteRepository;
    private final BarberoRepositoryPort barberoRepository;

    public CitaService(
            CitaRepositoryPort citaRepository,
            ClienteRepositoryPort clienteRepository,
            BarberoRepositoryPort barberoRepository
    ) {
        this.citaRepository = Objects.requireNonNull(citaRepository);
        this.clienteRepository = Objects.requireNonNull(clienteRepository);
        this.barberoRepository = Objects.requireNonNull(barberoRepository);
    }

    @Override
    public Cita registrar(UUID clienteId, UUID barberoId, LocalDateTime fechaHora) {
        validarCliente(clienteId);
        validarBarbero(barberoId);
        validarFechaFutura(fechaHora);
        validarDisponibilidad(barberoId, fechaHora);

        Cita cita = new Cita(
                UUID.randomUUID(),
                clienteId,
                barberoId,
                fechaHora
        );

        return citaRepository.guardar(cita);
    }

    @Override
    public Cita buscarPorId(UUID id) {
        Objects.requireNonNull(id, "El ID de la cita es obligatorio");

        return citaRepository.buscarPorId(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Cita no encontrada: " + id
                ));
    }

    @Override
    public List<Cita> buscarTodos() {
        return citaRepository.buscarTodos();
    }

    @Override
    public Cita reprogramar(UUID id, LocalDateTime nuevaFechaHora) {
        Cita cita = buscarPorId(id);

        validarFechaFutura(nuevaFechaHora);

        if (!cita.getFechaHora().equals(nuevaFechaHora)) {
            validarDisponibilidad(cita.getBarberoId(), nuevaFechaHora);
        }

        cita.reprogramar(nuevaFechaHora);

        return citaRepository.guardar(cita);
    }

    @Override
    public Cita cancelar(UUID id) {
        Cita cita = buscarPorId(id);
        cita.cancelar();

        return citaRepository.guardar(cita);
    }

    @Override
    public Cita completar(UUID id) {
        Cita cita = buscarPorId(id);
        cita.completar();

        return citaRepository.guardar(cita);
    }

    @Override
    public void eliminar(UUID id) {
        buscarPorId(id);
        citaRepository.eliminarPorId(id);
    }

    private void validarCliente(UUID clienteId) {
        Objects.requireNonNull(clienteId, "El ID del cliente es obligatorio");

        clienteRepository.buscarPorId(clienteId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Cliente no encontrado: " + clienteId
                ));
    }

    private void validarBarbero(UUID barberoId) {
        Objects.requireNonNull(barberoId, "El ID del barbero es obligatorio");

        barberoRepository.buscarPorId(barberoId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Barbero no encontrado: " + barberoId
                ));
    }

    private void validarFechaFutura(LocalDateTime fechaHora) {
        Objects.requireNonNull(fechaHora, "La fecha de la cita es obligatoria");

        if (!fechaHora.isAfter(LocalDateTime.now())) {
            throw new IllegalArgumentException(
                    "La fecha de la cita debe ser futura"
            );
        }
    }

    private void validarDisponibilidad(UUID barberoId, LocalDateTime fechaHora) {
        if (citaRepository.existeCitaActivaPorBarberoYFecha(barberoId, fechaHora)) {
            throw new BusinessConflictException(
                    "El barbero ya tiene una cita en esa fecha y hora"
            );
        }
    }
}