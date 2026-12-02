package com.rabb.barberbooking.infrastructure.web.controller;
import com.rabb.barberbooking.application.port.in.ClienteUseCase;
import com.rabb.barberbooking.domain.model.Cliente;
import com.rabb.barberbooking.infrastructure.web.dto.request.ActualizarClienteRequest;
import com.rabb.barberbooking.infrastructure.web.dto.request.RegistrarClienteRequest;
import com.rabb.barberbooking.infrastructure.web.dto.response.ClienteResponse;
import com.rabb.barberbooking.infrastructure.web.mapper.ClienteWebMapper;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/clientes")
public class ClienteController {

    private final ClienteUseCase clienteUseCase;

    public ClienteController(ClienteUseCase clienteUseCase) {
        this.clienteUseCase = clienteUseCase;
    }

    @PostMapping
    public ResponseEntity<ClienteResponse> registrar(
            @Valid @RequestBody RegistrarClienteRequest request
    ) {
        Cliente cliente = clienteUseCase.registrar(
                request.nombre(),
                request.telefono(),
                request.email()
        );

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ClienteWebMapper.toResponse(cliente));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ClienteResponse> buscarPorId(
            @PathVariable UUID id
    ) {
        Cliente cliente = clienteUseCase.buscarPorId(id);

        return ResponseEntity.ok(
                ClienteWebMapper.toResponse(cliente)
        );
    }

    @GetMapping
    public ResponseEntity<List<ClienteResponse>> buscarTodos() {

        List<ClienteResponse> clientes = clienteUseCase.buscarTodos()
                .stream()
                .map(ClienteWebMapper::toResponse)
                .toList();

        return ResponseEntity.ok(clientes);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ClienteResponse> actualizar(
            @PathVariable UUID id,
            @Valid @RequestBody ActualizarClienteRequest request
    ) {
        Cliente cliente = clienteUseCase.actualizar(
                id,
                request.nombre(),
                request.telefono(),
                request.email()
        );

        return ResponseEntity.ok(
                ClienteWebMapper.toResponse(cliente)
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(
            @PathVariable UUID id
    ) {
        clienteUseCase.eliminar(id);

        return ResponseEntity.noContent().build();
    }
}