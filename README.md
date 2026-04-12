# Lab 05 Backend - ARSW

Este repositorio contiene el backend del laboratorio 5 de ARSW. La meta del laboratorio era construir un tablero colaborativo en el que varias personas pudieran dibujar sobre una misma superficie compartida, cada una con un color diferente, y con la posibilidad de limpiar el tablero para todos.

En este proyecto el backend se resolvió con Java y Spring Boot. La aplicación expone una API REST simple que mantiene el estado del tablero en memoria y permite que el frontend sincronice los trazos periódicamente.

## Qué hace este backend

El servidor se encarga de:

- crear una sesión de usuario con un color asignado automáticamente
- almacenar los puntos dibujados en el tablero compartido
- entregar el estado actual completo del tablero
- borrar el tablero para todos los usuarios
- permitir peticiones desde el frontend React usando CORS

No se usó base de datos porque el laboratorio no lo exige. El estado vive en memoria mientras la aplicación está corriendo.

## Decisiones tomadas

Para este laboratorio elegí una solución pragmática. En lugar de usar WebSockets, el frontend consulta el estado del tablero cada cierto intervalo. Esto mantiene la aplicación simple, fácil de explicar y suficiente para demostrar colaboración en tiempo real a nivel de laboratorio.

La información principal que guarda el servidor es:

- usuarios conectados
- color asignado a cada usuario
- lista de puntos dibujados
- versión del tablero, para saber cuándo cambió el estado

## Estructura general

- `src/main/java/edu/eci/arsw/lab05/Lab05Application.java`: punto de entrada del proyecto
- `src/main/java/edu/eci/arsw/lab05/controller`: endpoints REST y manejo de errores
- `src/main/java/edu/eci/arsw/lab05/service`: lógica del tablero compartido
- `src/main/java/edu/eci/arsw/lab05/dto`: modelos usados en requests y responses
- `src/main/java/edu/eci/arsw/lab05/config`: configuración de CORS

## Endpoints disponibles

### `POST /api/users`

Crea una nueva sesión y responde con un identificador de usuario y un color.

Ejemplo de respuesta:

```json
{
  "userId": "user-1712900000000-1",
  "color": "#e63946"
}
```

### `GET /api/board`

Devuelve el estado actual del tablero.

### `POST /api/board/points`

Recibe un punto dibujado por un usuario.

Ejemplo de body:

```json
{
  "userId": "user-1712900000000-1",
  "x": 120,
  "y": 240,
  "radius": 18
}
```

### `POST /api/board/clear`

Borra el tablero completo para todos los usuarios.

Ejemplo de body:

```json
{
  "userId": "user-1712900000000-1"
}
```

## Cómo ejecutar el proyecto

### Requisitos

- Java 21 o superior
- Maven 3.9+

### Levantar el servidor

```bash
mvn spring-boot:run
```

Por defecto el backend queda en:

```text
http://localhost:8080
```

## Cómo validar que funciona

Puedes probarlo de dos maneras.

La primera es ejecutar el frontend del laboratorio y usar la aplicación completa.

La segunda es probar la API directamente con Postman o `curl`:

1. Crear un usuario con `POST /api/users`
2. Consultar el tablero con `GET /api/board`
3. Enviar puntos con `POST /api/board/points`
4. Borrar con `POST /api/board/clear`

## Qué se siguió para desarrollarlo

El trabajo se abordó en este orden:

1. leer el PDF del laboratorio y extraer los requisitos reales
2. definir una arquitectura simple con frontend y backend separados
3. crear el proyecto Spring Boot desde cero
4. modelar sesiones, puntos y estado del tablero
5. exponer endpoints REST para unir usuario, dibujar, consultar y borrar
6. habilitar CORS para que el frontend en React pudiera consumir la API
7. compilar y verificar el proyecto con Maven

## Limitaciones actuales

- el estado se pierde cuando el servidor se reinicia
- no hay autenticación ni persistencia
- la sincronización se hace por sondeo periódico, no por WebSockets

Para el alcance del laboratorio esto es suficiente y mantiene la solución clara.
