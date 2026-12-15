package com.sgac.repository;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import com.google.gson.stream.JsonToken;
import java.time.LocalDateTime;
import com.google.gson.JsonParseException;
import com.sgac.model.Cliente;
import com.sgac.model.Turno;
import java.io.IOException;
import java.lang.reflect.Type;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.ArrayList;
import java.util.List;

public class ArchivoRepository {
    private final Path directory;
    private final Gson gson = new GsonBuilder().setPrettyPrinting()
            .registerTypeAdapter(LocalDateTime.class, new TypeAdapter<LocalDateTime>() {
                @Override public void write(JsonWriter out, LocalDateTime value) throws IOException { if (value == null) out.nullValue(); else out.value(value.toString()); }
                @Override public LocalDateTime read(JsonReader in) throws IOException { if (in.peek() == JsonToken.NULL) { in.nextNull(); return null; } return LocalDateTime.parse(in.nextString()); }
            }).create();
    private static final Type CLIENTES = new TypeToken<List<Cliente>>(){}.getType();
    private static final Type TURNOS = new TypeToken<List<Turno>>(){}.getType();
    public ArchivoRepository(Path directory) { this.directory = directory; }
    public List<Cliente> leerClientes() { return leer("clientes.json", CLIENTES); }
    public List<Turno> leerTurnos() { return leer("turnos.json", TURNOS); }
    public List<Turno> leerHistorial() { return leer("historial.json", TURNOS); }
    public void guardarClientes(List<Cliente> datos) { guardar("clientes.json", datos); }
    public void guardarTurnos(List<Turno> datos) { guardar("turnos.json", datos); }
    public void guardarHistorial(List<Turno> datos) { guardar("historial.json", datos); }
    private <T> List<T> leer(String nombre, Type type) {
        Path file = directory.resolve(nombre);
        if (!Files.exists(file)) return new ArrayList<>();
        try { List<T> result = gson.fromJson(Files.readString(file, StandardCharsets.UTF_8), type); return result == null ? new ArrayList<>() : new ArrayList<>(result); }
        catch (IOException | JsonParseException ex) { throw new IllegalStateException("Error leyendo " + file + ": " + ex.getMessage(), ex); }
    }
    private void guardar(String nombre, Object datos) {
        try {
            Files.createDirectories(directory);
            Path destino = directory.resolve(nombre), temporal = directory.resolve(nombre + ".tmp");
            Files.writeString(temporal, gson.toJson(datos), StandardCharsets.UTF_8, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
            try { Files.move(temporal, destino, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE); }
            catch (AtomicMoveNotSupportedException ex) { Files.move(temporal, destino, StandardCopyOption.REPLACE_EXISTING); }
        } catch (IOException ex) { throw new IllegalStateException("Error guardando " + nombre + ": " + ex.getMessage(), ex); }
    }
}
