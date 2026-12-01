package com.rabb.barberbooking.domain.model;

import java.util.Objects;
import java.util.UUID;

public class Barbero {

    private final UUID id;
    private String nombre;
    private String telefono;

    public Barbero(UUID id, String nombre, String telefono) {
        this.id = Objects.requireNonNull(id, "El id no puede ser null");
        actualizarDatos(nombre, telefono);
    }

    public void actualizarDatos(String nombre, String telefono) {
        this.nombre = validarTexto(nombre, "El nombre es obligatorio");
        this.telefono = validarTexto(telefono, "El teléfono es obligatorio");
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
}