# API simple Spring Boot para Render

API mínima para justificar el despliegue manual de un backend Spring Boot en Render.

## Endpoints

- `GET /`
- `GET /api/saludo`
- `GET /api/estado`

## Ejecutar localmente

```bash
mvn spring-boot:run
```

Prueba:

```bash
curl http://localhost:8080/api/saludo
curl http://localhost:8080/api/estado
```

## Despliegue en Render

1. Subir este proyecto a GitHub.
2. En Render seleccionar **New > Web Service**.
3. Conectar el repositorio.
4. Seleccionar runtime **Docker**.
5. Si este proyecto está dentro de una carpeta, configurar **Root Directory** como `api-simple-springboot-render`.
6. Crear el servicio.
7. Ejecutar **Manual Deploy > Deploy latest commit**.
