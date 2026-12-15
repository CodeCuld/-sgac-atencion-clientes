package com.sgac.model;

import java.util.Objects;

public record Cliente(String id, String nombre, String telefono, String correo) {
    public Cliente {
        id = Objects.requireNonNull(id).trim();
        nombre = Objects.requireNonNull(nombre).trim();
        telefono = telefono == null ? "" : telefono.trim();
        correo = correo == null ? "" : correo.trim();
        if (id.isBlank() || nombre.isBlank()) throw new IllegalArgumentException("El código y el nombre son obligatorios.");
    }
}
