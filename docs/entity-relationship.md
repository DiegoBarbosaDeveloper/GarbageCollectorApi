# Diagrama Entidad-Relación

```mermaid
erDiagram
    USER {
        BIGINT id PK
        VARCHAR username
        VARCHAR email
        VARCHAR password
        VARCHAR role
    }

    RESIDUO {
        BIGINT id PK
        VARCHAR name
        VARCHAR categoria
        VARCHAR description
    }

    ROUTE {
        BIGINT id PK
        VARCHAR name
    }

    STOP {
        BIGINT id PK
        VARCHAR name
        DOUBLE latitude
        DOUBLE longitude
    }

    PLANTA_APROVECHAMIENTO {
        BIGINT id PK
        VARCHAR name
        VARCHAR address
        DOUBLE latitude
        DOUBLE longitude
    }

    COLLECTION_VEHICLE {
        BIGINT id PK
        VARCHAR plate
        DOUBLE capacity
        BIGINT planta_aprovechamiento_id FK
    }

    SCHENDULE {
        BIGINT id PK
        BIGINT route_id FK
    }

    REPORTE {
        BIGINT id PK
        BIGINT recycler_id FK
        BIGINT route_id FK
        BIGINT vehicle_id FK
        BIGINT residuo_id FK
        DECIMAL quantity
        TIMESTAMP created_at
        VARCHAR observations
    }

    ALERTA {
        BIGINT id PK
        VARCHAR title
        VARCHAR description
        VARCHAR type
        VARCHAR severity
        VARCHAR status
        BIGINT route_id FK
        BIGINT reporter_id FK
        TIMESTAMP created_at
    }

    ROUTE ||--o{ SCHENDULE : "tiene"
    ROUTE ||--o{ REPORTE : "se usa en"
    ROUTE ||--o{ ALERTA : "puede generar"
    ROUTE ||--o{ COLLECTION_VEHICLE : "asociada via vehicle_routes"
    STOP }o--o{ ROUTE : "route_stops"
    USER }o--o{ COLLECTION_VEHICLE : "vehicle_recyclers"
    ROUTE }o--o{ COLLECTION_VEHICLE : "vehicle_routes"
    PLANTA_APROVECHAMIENTO ||--o{ COLLECTION_VEHICLE : "sale desde"
    USER ||--o{ REPORTE : "genera"
    RESIDUO ||--o{ REPORTE : "clasifica"
    COLLECTION_VEHICLE ||--o{ REPORTE : "se asocia a"
    USER ||--o{ ALERTA : "reporta"
    RESIDUO ||--o{ ALERTA : "puede referenciar indirectamente"
```

## Nota

- `USER.role` usa el enum `CITIZEN`, `RECYCLER`, `OPERATORS`, `SYSADMIN`.
- `RESIDUO.categoria` usa el enum `CategoriaResiduo`.
- `SCHENDULE` conserva el nombre solicitado por consistencia con el código actual.
