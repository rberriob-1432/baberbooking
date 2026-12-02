package com.rabb.barberbooking.infrastructure.persistence.adapter;
import com.rabb.barberbooking.application.port.out.ClienteRepositoryPort;
import com.rabb.barberbooking.domain.model.Cliente;
import com.rabb.barberbooking.infrastructure.persistence.mapper.ClienteMapper;
import com.rabb.barberbooking.infrastructure.persistence.repository.ClienteJpaRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Component
public class ClientePersistenceAdapter implements ClienteRepositoryPort {

    private final ClienteJpaRepository repository;

    public ClientePersistenceAdapter(ClienteJpaRepository repository) {
        this.repository = repository;
    }

    @Override
    public Cliente guardar(Cliente cliente) {
        return ClienteMapper.toDomain(
                repository.save(ClienteMapper.toEntity(cliente))
        );
    }

    @Override
    public Optional<Cliente> buscarPorId(UUID id) {
        return repository.findById(id)
                .map(ClienteMapper::toDomain);
    }

    @Override
    public List<Cliente> buscarTodos() {
        return repository.findAll()
                .stream()
                .map(ClienteMapper::toDomain)
                .toList();
    }

    @Override
    public void eliminarPorId(UUID id) {
        repository.deleteById(id);
    }
}