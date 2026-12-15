package com.sgac.service;

import com.sgac.model.*;
import com.sgac.repository.ArchivoRepository;
import java.time.LocalDateTime;
import java.util.*;

public class TurnoService {
    private final ArchivoRepository repository;
    private final Deque<Turno> cola = new ArrayDeque<>();
    private final Deque<EstadoAnterior> pilaDeshacer = new ArrayDeque<>();
    private final List<Turno> historial = new ArrayList<>();
    private int siguiente = 1;
    private record EstadoAnterior(List<Turno> cola, List<Turno> historial, int siguiente) {}
    public TurnoService(ArchivoRepository repository) { this.repository = repository; }
    public void cargar() {
        cola.clear(); pilaDeshacer.clear(); historial.clear();
        repository.leerTurnos().stream().filter(t -> t.estado() == EstadoTurno.PENDIENTE).forEach(cola::addLast);
        historial.addAll(repository.leerHistorial());
        int max = java.util.stream.Stream.concat(cola.stream(), historial.stream()).map(Turno::numero)
                .map(s -> s.replace("T-", "")).mapToInt(s -> { try { return Integer.parseInt(s); } catch (NumberFormatException e) { return 0; } }).max().orElse(0);
        siguiente = max + 1;
    }
    public Turno generar(String clienteId, String nombre) {
        guardarEstado();
        Turno turno = new Turno(String.format(Locale.ROOT, "T-%03d", siguiente++), clienteId, nombre, LocalDateTime.now(), null, EstadoTurno.PENDIENTE, "");
        cola.addLast(turno); persistir(); return turno;
    }
    public Optional<Turno> siguienteEnCola() { return Optional.ofNullable(cola.peekFirst()); }
    public Optional<Turno> atenderSiguiente() {
        if (cola.isEmpty()) return Optional.empty();
        guardarEstado(); Turno original = cola.removeFirst();
        Turno atendido = original.conEstado(EstadoTurno.ATENDIDO, LocalDateTime.now(), "");
        historial.add(atendido); persistir(); return Optional.of(atendido);
    }
    public boolean cancelar(String numero, String motivo) {
        Turno encontrado = cola.stream().filter(t -> t.numero().equalsIgnoreCase(numero)).findFirst().orElse(null);
        if (encontrado == null) return false;
        guardarEstado(); cola.remove(encontrado); historial.add(encontrado.conEstado(EstadoTurno.CANCELADO, LocalDateTime.now(), motivo)); persistir(); return true;
    }
    public boolean deshacer() {
        if (pilaDeshacer.isEmpty()) return false;
        EstadoAnterior anterior = pilaDeshacer.pop(); cola.clear(); anterior.cola().forEach(cola::addLast);
        historial.clear(); historial.addAll(anterior.historial()); siguiente = anterior.siguiente(); persistir(); return true;
    }
    private void guardarEstado() { pilaDeshacer.push(new EstadoAnterior(List.copyOf(cola), List.copyOf(historial), siguiente)); }
    public List<Turno> listarCola() { return List.copyOf(cola); }
    public List<Turno> listarHistorial() { return List.copyOf(historial); }
    public int cantidadPendiente() { return cola.size(); }
    public int cantidadAtendida() { return (int) historial.stream().filter(t -> t.estado() == EstadoTurno.ATENDIDO).count(); }
    public int cantidadCancelada() { return (int) historial.stream().filter(t -> t.estado() == EstadoTurno.CANCELADO).count(); }
    public int cantidadDeshacer() { return pilaDeshacer.size(); }
    public List<Turno> filtrarHistorial(EstadoTurno estado) { return historial.stream().filter(t -> estado == null || t.estado() == estado).toList(); }
    private void persistir() { repository.guardarTurnos(listarCola()); repository.guardarHistorial(listarHistorial()); }
}
