# SGAC - Sistema de Gestión de Atención de Clientes

Aplicación de escritorio desarrollada con Java 21 y Swing para registrar clientes, generar turnos, administrar una cola de espera, atender y cancelar turnos, deshacer operaciones recientes y consultar estadísticas e historial.

## Requisitos

- JDK 21 (configurar `JAVA_HOME`).
- Apache Maven 3.9 o superior.
- IntelliJ IDEA. Para editar visualmente los formularios `.form`, utilizar IntelliJ IDEA con soporte para GUI Designer.

## Abrir en IntelliJ IDEA

1. Descomprimir el proyecto.
2. Abrir IntelliJ IDEA y elegir **File > Open**.
3. Seleccionar el archivo `pom.xml` de la carpeta descomprimida.
4. Cuando IntelliJ lo solicite, importar el proyecto como Maven.
5. En **File > Project Structure > Project**, seleccionar JDK 21 y nivel de lenguaje 21.
6. Esperar a que Maven descargue Gson y JUnit.
7. Ejecutar `com.sgac.Main` desde `src/main/java`, o ejecutar `mvn compile exec:java` desde la terminal.

## Ejecutar desde Maven

```bash
mvn clean test
mvn compile exec:java
```

Para generar el paquete compilado:

```bash
mvn clean package
```

## Formularios IntelliJ GUI Designer

Los archivos `.form` se encuentran en `src/main/java/com/sgac/view/` y declaran su clase asociada mediante `bind-to-class`. Incluyen controles reales de las pantallas SGAC y pueden abrirse y editarse con el GUI Designer de IntelliJ IDEA. La interfaz Swing se construye explícitamente en las clases Java para que el proyecto también pueda compilarse mediante Maven estándar sin depender de un paso de generación de código propietario del IDE. Los formularios son la descripción visual asociada a esas pantallas; los componentes Swing de ejecución se crean en sus clases correspondientes.

> Nota de compatibilidad: Maven estándar no compila automáticamente archivos `.form` de IntelliJ. Por eso el arranque y la compilación Maven no dependen del generador de formularios. Si se modifica un formulario, mantener los controles y nombres coherentes con la clase Java asociada.

## Funcionalidades

- Registro, actualización, búsqueda y listado de clientes.
- Generación de turnos consecutivos.
- Cola FIFO basada en `ArrayDeque`.
- Atención del siguiente turno y cancelación de turnos pendientes.
- Pila LIFO de instantáneas para deshacer las últimas operaciones de turnos.
- Historial filtrable de atendidos y cancelados.
- Estadísticas de clientes, pendientes, atendidos y cancelados.
- Persistencia JSON local mediante Gson.

## Colecciones y programación funcional

- `LinkedHashMap<String, Cliente>`: clientes indexados por código, conservando orden de inserción.
- `ArrayDeque<Turno>`: cola de espera.
- `ArrayDeque<EstadoAnterior>`: pila de estados para deshacer.
- `ArrayList<Turno>`: historial.
- `Stream`, `filter`, `map`, `count` y `toList`: búsquedas y estadísticas.
- `Cliente` y `Turno` son records inmutables; las modificaciones producen nuevos valores.


## Datos de demostración

La carpeta `data/` incluye clientes y turnos ficticios para explorar el directorio, generar turnos, atender la cola y consultar el historial. Los contactos usan el dominio reservado `.test`. Para comenzar con registros vacíos, reemplaza el contenido de los tres archivos JSON por `[]` antes de iniciar la aplicación.
## Persistencia y limitaciones

Los archivos se crean en la carpeta `data/` relativa al directorio de trabajo:

- `clientes.json`
- `turnos.json` (turnos que permanecen pendientes)
- `historial.json` (turnos atendidos y cancelados)

La escritura usa un archivo temporal y reemplazo del destino. Se recomienda respaldar periódicamente la carpeta `data`. La pila de deshacer es temporal y se pierde al cerrar la aplicación. Es una aplicación local, de un solo usuario, sin sincronización de red ni base de datos.

## Pruebas

Ejecutar `mvn test`. Las pruebas cubren registro y duplicados de clientes, orden FIFO, cancelación, deshacer y persistencia JSON.

## Uso rápido

1. En **Clientes**, registrar un cliente con código y nombre (son obligatorios).
2. En **Atención y cola**, introducir el código y generar un turno.
3. Pulsar **Atender siguiente** para atender por orden de llegada.
4. Para cancelar, introducir el número de turno y un motivo.
5. **Deshacer última operación** restaura la cola y el historial al estado anterior a la última operación de turnos.
6. Consultar **Historial y estadísticas** para revisar resultados.

## Consideraciones

El botón de deshacer cubre generación, atención y cancelación de turnos; no revierte modificaciones de datos de clientes. Los archivos JSON deben conservarse juntos. No introducir datos personales reales en equipos compartidos sin establecer controles de acceso y copias de seguridad.
