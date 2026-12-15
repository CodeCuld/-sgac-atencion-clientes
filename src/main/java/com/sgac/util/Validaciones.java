package com.sgac.util;

public final class Validaciones {
    private Validaciones() {}
    public static void validarCliente(String id, String nombre, String telefono, String correo) {
        if (id == null || id.isBlank()) throw new IllegalArgumentException("Ingrese el código del cliente.");
        if (nombre == null || nombre.isBlank()) throw new IllegalArgumentException("Ingrese el nombre del cliente.");
        if (telefono != null && !telefono.isBlank() && !telefono.matches("[0-9+() -]{6,20}")) throw new IllegalArgumentException("El teléfono contiene caracteres no válidos.");
        if (correo != null && !correo.isBlank() && !correo.matches("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$")) throw new IllegalArgumentException("Ingrese un correo válido.");
    }
}
