package com.sgac.model;

import java.time.LocalDateTime;
import java.util.Objects;

public record Turno(String numero, String clienteId, String nombreCliente, LocalDateTime fechaCreacion,
                    LocalDateTime fechaAtencion, EstadoTurno estado, String motivo) {
    public Turno {
        Objects.requireNonNull(numero); Objects.requireNonNull(clienteId); Objects.requireNonNull(nombreCliente);
        Objects.requireNonNull(fechaCreacion); Objects.requireNonNull(estado);
        motivo = motivo == null ? "" : motivo;
    }
    public Turno conEstado(EstadoTurno nuevo, LocalDateTime fecha, String detalle) {
        return new Turno(numero, clienteId, nombreCliente, fechaCreacion, fecha, nuevo, detalle);
    }
}
