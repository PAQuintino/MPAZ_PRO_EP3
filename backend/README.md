# Backend MPAZ PRO - 4 microservicios

Servicios independientes Spring Boot 3.3.5 / Java 17 / Spring Data JPA / MySQL.

| Servicio | Puerto | Base de datos | Ruta base |
|---|---:|---|---|
| users-service | 8081 | mpaz_usuarios | /api/usuarios |
| contents-service | 8082 | mpaz_contenidos | /api/contenidos |
| activities-service | 8083 | mpaz_actividades | /api/actividades |
| progress-service | 8084 | mpaz_progresos | /api/progresos |

## Inicio
1. Iniciar MySQL: `docker compose up -d`.
2. En cada carpeta ejecutar `mvn spring-boot:run`.
3. Configurar `DB_URL`, `DB_USER` y `DB_PASSWORD` si corresponde.

Cada servicio expone GET colección, GET por id, POST, PUT y DELETE. Progreso también expone GET `/api/progresos/estudiante/{studentId}`.

**Nota:** estos servicios son una base funcional de CRUD. Aún se deben integrar las pantallas Android a los endpoints y completar reglas de negocio, autenticación/autorización y pruebas de integración antes de considerar la evaluación terminada.
