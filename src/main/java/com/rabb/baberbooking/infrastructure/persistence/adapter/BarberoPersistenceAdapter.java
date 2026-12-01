package com.rabb.barberbooking.infrastructure.persistence.adapter;
import com.rabb.barberbooking.application.port.out.BarberoRepositoryPort;
import com.rabb.barberbooking.domain.model.Barbero;
import com.rabb.barberbooking.infrastructure.persistence.mapper.BarberoMapper;
import com.rabb.barberbooking.infrastructure.persistence.repository.BarberoJpaRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Component
public class BarberoPersistenceAdapter implements BarberoRepositoryPort {

    private final BarberoJpaRepository repository;

    public BarberoPersistenceAdapter(BarberoJpaRepository repository) {
        this.repository = repository;
    }

    @Override
    public Barbero guardar(Barbero barbero) {
        return BarberoMapper.toDomain(
                repository.save(BarberoMapper.toEntity(barbero))
        );
    }

    @Override
    public Optional<Barbero> buscarPorId(UUID id) {
        return repository.findById(id)
                .map(BarberoMapper::toDomain);
    }

    @Override
    public List<Barbero> buscarTodos() {
        return repository.findAll()
                .stream()
                .map(BarberoMapper::toDomain)
                .toList();
    }

    @Override
    public void eliminarPorId(UUID id) {
        repository.deleteById(id);
    }
}