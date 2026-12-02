package com.rabb.barberbooking.infrastructure.web.controller;
import com.rabb.barberbooking.application.port.in.BarberoUseCase;
import com.rabb.barberbooking.domain.model.Barbero;
import com.rabb.barberbooking.infrastructure.web.dto.request.ActualizarBarberoRequest;
import com.rabb.barberbooking.infrastructure.web.dto.request.RegistrarBarberoRequest;
import com.rabb.barberbooking.infrastructure.web.dto.response.BarberoResponse;
import com.rabb.barberbooking.infrastructure.web.mapper.BarberoWebMapper;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/barberos")
public class BarberoController {

    private final BarberoUseCase barberoUseCase;

    public BarberoController(BarberoUseCase barberoUseCase) {
        this.barberoUseCase = barberoUseCase;
    }

    @PostMapping
    public ResponseEntity<BarberoResponse> registrar(
            @Valid @RequestBody RegistrarBarberoRequest request
    ) {
        Barbero barbero = barberoUseCase.registrar(
                request.nombre(),
                request.telefono()
        );

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(BarberoWebMapper.toResponse(barbero));
    }

    @GetMapping("/{id}")
    public ResponseEntity<BarberoResponse> buscarPorId(
            @PathVariable UUID id
    ) {
        Barbero barbero = barberoUseCase.buscarPorId(id);

        return ResponseEntity.ok(
                BarberoWebMapper.toResponse(barbero)
        );
    }

    @GetMapping
    public ResponseEntity<List<BarberoResponse>> buscarTodos() {

        List<BarberoResponse> barberos = barberoUseCase.buscarTodos()
                .stream()
                .map(BarberoWebMapper::toResponse)
                .toList();

        return ResponseEntity.ok(barberos);
    }

    @PutMapping("/{id}")
    public ResponseEntity<BarberoResponse> actualizar(
            @PathVariable UUID id,
            @Valid @RequestBody ActualizarBarberoRequest request
    ) {
        Barbero barbero = barberoUseCase.actualizar(
                id,
                request.nombre(),
                request.telefono()
        );

        return ResponseEntity.ok(
                BarberoWebMapper.toResponse(barbero)
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable UUID id) {

        barberoUseCase.eliminar(id);

        return ResponseEntity.noContent().build();
    }
}