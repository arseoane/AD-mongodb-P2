# API REST de Pokémon y entrenadores

API Java 17 con Spring Boot y MongoDB. Al iniciar, crea las colecciones `pokemon`
y `entrenadores` si todavía no existen. Los identificadores se generan en MongoDB.

## Ejecución

Se necesita MongoDB accesible en `mongodb://localhost:27017` y Maven instalado.
La URI se puede cambiar mediante la variable de entorno `MONGODB_URI`.

```bash
mvn spring-boot:run
```

## Endpoints

| Método | Ruta | Acción |
|---|---|---|
| POST | `/api/entrenadores` | Crear entrenador |
| GET | `/api/entrenadores` | Listar entrenadores |
| GET | `/api/entrenadores/{id}` | Consultar entrenador |
| PUT | `/api/entrenadores/{id}` | Modificar entrenador |
| DELETE | `/api/entrenadores/{id}` | Eliminar entrenador sin Pokémon asociados |
| POST | `/api/pokemon` | Crear Pokémon |
| GET | `/api/pokemon` | Listar Pokémon |
| GET | `/api/pokemon/{id}` | Consultar Pokémon |
| GET | `/api/pokemon/{id}/entrenador` | Consultar el entrenador de un Pokémon |
| PUT | `/api/pokemon/{id}` | Modificar Pokémon |
| DELETE | `/api/pokemon/{id}` | Eliminar Pokémon |

El `trainerId` enviado al crear o modificar un Pokémon debe corresponder a un
entrenador existente. Las solicitudes inválidas devuelven `400`, los recursos
inexistentes `404` y los conflictos de borrado `409`.

### Ejemplos de cuerpos JSON

Entrenador:

```json
{
  "nombre": "Ash",
  "edad": 10,
  "ciudad": "Pueblo Paleta"
}
```

Pokémon (sustituye `trainerId` por el `id` devuelto al crear el entrenador):

```json
{
  "nombre": "Pikachu",
  "tipo": ["Eléctrico"],
  "nivel": 5,
  "habilidades": ["Impactrueno", "Ataque rápido"],
  "trainerId": "ID_DEL_ENTRENADOR"
}
```
