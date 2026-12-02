package com.rabb.barberbooking.infrastructure.persistence.adapter;
import com.rabb.barberbooking.application.port.out.CitaRepositoryPort;
import com.rabb.barberbooking.domain.enums.EstadoCita;
import com.rabb.barberbooking.domain.model.Cita;
import com.rabb.barberbooking.infrastructure.persistence.mapper.CitaMapper;
import com.rabb.barberbooking.infrastructure.persistence.repository.CitaJpaRepository;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Component
public class CitaPersistenceAdapter implements CitaRepositoryPort {

    private final CitaJpaRepository repository;

    public CitaPersistenceAdapter(CitaJpaRepository repository) {
        this.repository = repository;
    }

    @Override
    public Cita guardar(Cita cita) {
        return CitaMapper.toDomain(
                repository.save(CitaMapper.toEntity(cita))
        );
    }

    @Override
    public Optional<Cita> buscarPorId(UUID id) {
        return repository.findById(id)
                .map(CitaMapper::toDomain);
    }

    @Override
    public List<Cita> buscarTodos() {
        return repository.findAll()
                .stream()
                .map(CitaMapper::toDomain)
                .toList();
    }

    @Override
    public void eliminarPorId(UUID id) {
        repository.deleteById(id);
    }

    @Override
    public boolean existeCitaActivaPorBarberoYFecha(
            UUID barberoId,
            LocalDateTime fechaHora
    ) {
        return repository.existsByBarberoIdAndFechaHoraAndEstado(
                barberoId,
                fechaHora,
                EstadoCita.PROGRAMADA
        );
    }
}