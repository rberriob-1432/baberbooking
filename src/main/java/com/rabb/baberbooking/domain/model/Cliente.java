package com.rabb.barberbooking.domain.model;

import java.util.Objects;
import java.util.UUID;

public class Cliente {

    private final UUID id;
    private String nombre;
    private String telefono;
    private String email;

    public Cliente(UUID id, String nombre, String telefono, String email) {
        this.id = Objects.requireNonNull(id, "El id no puede ser null");
        actualizarDatos(nombre, telefono, email);
    }

    public void actualizarDatos(String nombre, String telefono, String email) {
        this.nombre = validarTexto(nombre, "El nombre es obligatorio");
        this.telefono = validarTexto(telefono, "El teléfono es obligatorio");
        this.email = validarTexto(email, "El email es obligatorio");
    }

    private String validarTexto(String valor, String mensaje) {
        if (valor == null || valor.isBlank()) {
            throw new IllegalArgumentException(mensaje);
        }
        return valor.trim();
    }

    public UUID getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getTelefono() {
        return telefono;
    }

    public String getEmail() {
        return email;
    }
}