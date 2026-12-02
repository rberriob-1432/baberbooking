package com.rabb.barberbooking.infrastructure.web.controller;

import com.rabb.barberbooking.application.port.in.CitaUseCase;
import com.rabb.barberbooking.domain.model.Cita;
import com.rabb.barberbooking.infrastructure.web.dto.request.RegistrarCitaRequest;
import com.rabb.barberbooking.infrastructure.web.dto.request.ReprogramarCitaRequest;
import com.rabb.barberbooking.infrastructure.web.dto.response.CitaResponse;
import com.rabb.barberbooking.infrastructure.web.mapper.CitaWebMapper;
import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/citas")
public class CitaController {

    private final CitaUseCase citaUseCase;

    public CitaController(CitaUseCase citaUseCase) {
        this.citaUseCase = citaUseCase;
    }

    @PostMapping
    public ResponseEntity<CitaResponse> registrar(
            @Valid @RequestBody RegistrarCitaRequest request
    ) {
        Cita cita = citaUseCase.registrar(
                request.clienteId(),
                request.barberoId(),
                request.fechaHora()
        );

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(CitaWebMapper.toResponse(cita));
    }

    @GetMapping("/{id}")
    public ResponseEntity<CitaResponse> buscarPorId(
            @PathVariable UUID id
    ) {
        Cita cita = citaUseCase.buscarPorId(id);

        return ResponseEntity.ok(
                CitaWebMapper.toResponse(cita)
        );
    }

    @GetMapping
    public ResponseEntity<List<CitaResponse>> buscarTodos() {

        List<CitaResponse> citas = citaUseCase.buscarTodos()
                .stream()
                .map(CitaWebMapper::toResponse)
                .toList();

        return ResponseEntity.ok(citas);
    }

    @PatchMapping("/{id}/reprogramar")
    public ResponseEntity<CitaResponse> reprogramar(
            @PathVariable UUID id,
            @Valid @RequestBody ReprogramarCitaRequest request
    ) {
        Cita cita = citaUseCase.reprogramar(
                id,
                request.nuevaFechaHora()
        );

        return ResponseEntity.ok(
                CitaWebMapper.toResponse(cita)
        );
    }

    @PatchMapping("/{id}/cancelar")
    public ResponseEntity<CitaResponse> cancelar(
            @PathVariable UUID id
    ) {
        Cita cita = citaUseCase.cancelar(id);

        return ResponseEntity.ok(
                CitaWebMapper.toResponse(cita)
        );
    }

    @PatchMapping("/{id}/completar")
    public ResponseEntity<CitaResponse> completar(
            @PathVariable UUID id
    ) {
        Cita cita = citaUseCase.completar(id);

        return ResponseEntity.ok(
                CitaWebMapper.toResponse(cita)
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(
            @PathVariable UUID id
    ) {
        citaUseCase.eliminar(id);

        return ResponseEntity.noContent().build();
    }
}