package com.sgac.service;

import com.sgac.model.Cliente;
import com.sgac.repository.ArchivoRepository;
import java.util.*;

public class ClienteService {
    private final ArchivoRepository repository;
    private final Map<String, Cliente> clientes = new LinkedHashMap<>();
    public ClienteService(ArchivoRepository repository) { this.repository = repository; }
    public void cargar() { clientes.clear(); repository.leerClientes().forEach(c -> clientes.put(c.id(), c)); }
    public Cliente registrar(String id, String nombre, String telefono, String correo) {
        String key = id == null ? "" : id.trim();
        if (clientes.containsKey(key)) throw new IllegalArgumentException("Ya existe un cliente con ese código.");
        Cliente cliente = new Cliente(key, nombre, telefono, correo); clientes.put(cliente.id(), cliente); guardar(); return cliente;
    }
    public Cliente actualizar(String id, String nombre, String telefono, String correo) {
        if (!clientes.containsKey(id)) throw new IllegalArgumentException("No se encontró el cliente.");
        Cliente cliente = new Cliente(id, nombre, telefono, correo); clientes.put(id, cliente); guardar(); return cliente;
    }
    public Optional<Cliente> buscar(String id) { return Optional.ofNullable(clientes.get(id)); }
    public List<Cliente> listar() { return List.copyOf(clientes.values()); }
    public List<Cliente> buscarTexto(String texto) {
        String q = texto == null ? "" : texto.toLowerCase(Locale.ROOT).trim();
        return clientes.values().stream().filter(c -> c.id().toLowerCase(Locale.ROOT).contains(q) || c.nombre().toLowerCase(Locale.ROOT).contains(q) || c.telefono().contains(q)).toList();
    }
    private void guardar() { repository.guardarClientes(listar()); }
}
