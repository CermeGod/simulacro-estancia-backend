# Simulacro final — Estancia (backend)

**Gabriel Cermeño Yance — Grupo 5.** Implementación del registro, consulta por dos campos y reporte de Estancia para Arquitectura de Aplicaciones Web. Parte del backend hotelero entregado por el profesor; se conserva el modelo del grupo y los endpoints de apoyo. Reserva y las demás tablas son dependencias de datos de Estancia, no son la implementación individual presentada aquí.

## Requisitos

Java 17+, PostgreSQL, y conexión a Internet para Maven Wrapper. El frontend está en el repositorio [Frontend de Estancia](https://github.com/CermeGod/simulacro-estancia-frontend).

## Base de datos

Crea una base PostgreSQL vacía llamada `simulacro_estancia`, con pgAdmin o psql. Abre el Query Tool conectado a esa base y ejecuta `SQL_postgresql.sql` una sola vez. El script crea las tablas y carga datos de ejemplo; no contiene DROP TABLE. Las reservas precargadas sirven para registrar estancias.

## Arranque en Windows (PowerShell)

```powershell
$env:DB_USERNAME = "postgres"
$env:DB_PASSWORD = "TU_CLAVE_POSTGRES"
.\mvnw.cmd spring-boot:run
```

La URL por defecto es `jdbc:postgresql://localhost:5432/simulacro_estancia`. Para cambiarla, define `DB_URL`. No subas contraseñas reales al repositorio. En Linux/macOS usa `./mvnw spring-boot:run` con las mismas variables de entorno.

## Endpoints

- `GET /api/util/listaReservas` y `GET /api/util/listaEstadoEstancia`: datos de los selectores.
- `POST /url/estancia`: registra una estancia con reserva y estado existentes.
- `GET /url/estancia/{id}`: comprueba un registro.
- `GET /url/estancia/consulta?a=1&b=16`: filtra por ID de reserva y estado; ambos son opcionales.
- `GET /url/estancia/reporte`: agrupa el número de estancias por estado para el gráfico.

Importa `Postman_estancia.json` para probarlos con `http://localhost:8091`. Cada POST crea un registro. Ejemplo:

```json
{"reserva":{"idReserva":1},"estadoEstancia":{"idDataCatalogo":16},"checkInReal":"2026-12-01T14:00:00","observaciones":"Check-in sin novedades"}
```

El login de demostración cargado por el SQL usa `expo5` / `Simulacro2026`. Es solo para datos de prueba; los endpoints del ejercicio están abiertos en la base del profesor. Este proyecto es académico y no está configurado para producción.
