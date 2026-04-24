# Controladores, DTOs y Codigos HTTP

Este documento resume los controladores actuales, sus endpoints, los DTOs que usan y los codigos de estado que retornan.

## Estructura Comun de Respuesta

Todos los endpoints usan el envoltorio `ApiResponse<T>` en el cuerpo de respuesta, con campos:
- `succes`
- `massage`
- `code`
- `errors`
- `data`
- `timestamp`
- `path`

## Controladores

## 1) AuthController
- Base path: `/api/auth`
- Endpoint: `POST /register`
- Request DTO: `RegisterRequest`
- Response DTO: `AuthResponse` (envuelto en `ApiResponse<AuthResponse>`)
- Codigos:
- `201 Created` cuando el registro es exitoso
- `400 Bad Request` por validaciones/reglas de negocio (via `GlobalExceptionHandler`)
- `500 Internal Server Error` si ocurre error inesperado

- Endpoint: `POST /login`
- Request DTO: `LoginRequest`
- Response DTO: `AuthResponse` (envuelto en `ApiResponse<AuthResponse>`)
- Codigos:
- `200 OK` cuando las credenciales son correctas
- `401 Unauthorized` cuando las credenciales no son validas
- `400 Bad Request` por validaciones de entrada
- `500 Internal Server Error` si ocurre error inesperado

## 2) StopController
- Base path: `/api/stops`
- Endpoint: `POST /`
- Request DTO: `StopRequest`
- Response DTO: `StopResponse`
- Codigos: `201`, `400`, `500`

- Endpoint: `GET /`
- Response DTO: `List<StopResponse>`
- Codigos: `200`, `500`

## 3) RouteController
- Base path: `/api/routes`
- Endpoint: `POST /`
- Request DTO: `RouteRequest`
- Response DTO: `RouteResponse`
- Codigos: `201`, `400`, `500`

- Endpoint: `GET /`
- Response DTO: `List<RouteResponse>`
- Codigos: `200`, `500`

## 4) CollectionVehicleController
- Base path: `/api/vehicles`
- Endpoint: `POST /`
- Request DTO: `CollectionVehicleRequest`
- Response DTO: `CollectionVehicleResponse`
- Codigos: `201`, `400`, `500`

- Endpoint: `GET /`
- Response DTO: `List<CollectionVehicleResponse>`
- Codigos: `200`, `500`

## 5) ScheduleController
- Base path: `/api/schendules`
- Endpoint: `POST /`
- Request DTO: `ScheduleRequest`
- Response DTO: `ScheduleResponse`
- Codigos: `201`, `400`, `500`

- Endpoint: `GET /`
- Response DTO: `List<ScheduleResponse>`
- Codigos: `200`, `500`

## 6) WasteController
- Base path: `/api/residuos`
- Endpoint: `POST /`
- Request DTO: `WasteRequest`
- Response DTO: `WasteResponse`
- Codigos: `201`, `400`, `500`

- Endpoint: `GET /`
- Response DTO: `List<WasteResponse>`
- Codigos: `200`, `500`

## 7) RecyclingPlantController
- Base path: `/api/plantas`
- Endpoint: `POST /`
- Request DTO: `RecyclingPlantRequest`
- Response DTO: `RecyclingPlantResponse`
- Codigos: `201`, `400`, `500`

- Endpoint: `GET /`
- Response DTO: `List<RecyclingPlantResponse>`
- Codigos: `200`, `500`

## 8) ReportController
- Base path: `/api/reportes`
- Endpoint: `POST /`
- Request DTO: `ReportRequest`
- Response DTO: `ReportResponse`
- Codigos: `201`, `400`, `500`

- Endpoint: `GET /`
- Response DTO: `List<ReportResponse>`
- Codigos: `200`, `500`

## 9) AlertController
- Base path: `/api/alertas`
- Endpoint: `POST /`
- Request DTO: `AlertRequest`
- Response DTO: `AlertResponse`
- Codigos: `201`, `400`, `500`

- Endpoint: `GET /`
- Response DTO: `List<AlertResponse>`
- Codigos: `200`, `500`

## 10) TestController
- Base path: `/api/test`
- Endpoint: `GET /public`
- Response DTO: `Map<String, String>`
- Codigos: `200`

- Endpoint: `GET /user`
- Response DTO: `Map<String, String>`
- Codigos: `200`, `401`, `403`

- Endpoint: `GET /admin`
- Response DTO: `Map<String, String>`
- Codigos: `200`, `401`, `403`

## Lista Global de Request DTOs
- `RegisterRequest`
- `LoginRequest`
- `StopRequest`
- `RouteRequest`
- `CollectionVehicleRequest`
- `ScheduleRequest`
- `WasteRequest`
- `RecyclingPlantRequest`
- `ReportRequest`
- `AlertRequest`

## Lista Global de Response DTOs
- `ApiResponse<T>`
- `AuthResponse`
- `StopResponse`
- `RouteResponse`
- `CollectionVehicleResponse`
- `ScheduleResponse`
- `WasteResponse`
- `RecyclingPlantResponse`
- `ReportResponse`
- `AlertResponse`
- `UserResponse`
