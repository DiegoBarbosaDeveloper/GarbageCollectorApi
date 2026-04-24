# Seguridad Actual del Proyecto

## 1) Enfoque General

La aplicacion usa Spring Security con esquema stateless y JWT.

- Configuracion principal: `SecurityConfig`
- Filtro JWT: `JwtAuthenticationFilter`
- Servicio de token: `JwtTokenService`
- Password hashing: `BCryptPasswordEncoder`

## 2) Politicas de Autorizacion

Reglas configuradas actualmente:

- `OPTIONS /**` -> `permitAll` (preflight CORS abierto)
- `/api/auth/**` -> `permitAll`
- `/api/test/public` -> `permitAll`
- `/api/test/admin` -> requiere rol `SYSADMIN`
- `/api/test/user` -> requiere autenticacion
- Cualquier otra ruta -> requiere autenticacion

## 3) Acceso de Autenticacion "para mas personas"

Para ampliar acceso a autenticacion, se habilito:

- Acceso publico a todo `/api/auth/**`
- CORS global con:
- Origenes: `*` (via `allowedOriginPatterns`)
- Metodos: `GET, POST, PUT, PATCH, DELETE, OPTIONS`
- Headers: `*`
- Exposed headers: `Authorization`
- `allowCredentials=false`

Esto permite que clientes frontend y herramientas externas consuman los endpoints de auth desde distintos origenes.

## 4) Manejo de Sesion y CSRF

- `SessionCreationPolicy.STATELESS`: no se usa sesion de servidor.
- `csrf().disable()`: coherente para API stateless basada en token.

## 5) JWT Usado Actualmente

`JwtTokenService` implementa JWT con `alg: none` (no firmado), con claims:

- `sub`: username
- `roles`: lista de roles
- `iat`: fecha de emision (epoch)
- `exp`: expiracion (epoch)

El token se valida por formato y expiracion.

Nota importante:
- Aunque es "JWT real" estructuralmente, `alg: none` NO provee integridad criptografica.
- Recomendado para produccion: migrar a JWT firmado (por ejemplo HS256/RS256) y validar firma.

## 6) Filtro de Autenticacion

`JwtAuthenticationFilter`:

- Lee `Authorization: Bearer <token>`
- Valida token
- Extrae username y authorities
- Inyecta `UsernamePasswordAuthenticationToken` en `SecurityContext`

## 7) Passwords

Las contrasenas de usuarios se almacenan con BCrypt:

- Hash al registrar (`PasswordEncoder.encode`)
- Comparacion segura al login (`PasswordEncoder.matches`)

## 8) Errores de Seguridad y API

Con `GlobalExceptionHandler`:

- `IllegalArgumentException` -> `400 Bad Request`
- `MethodArgumentNotValidException` -> `400 Bad Request`
- `Exception` -> `500 Internal Server Error`

Adicionalmente, auth login devuelve `401 Unauthorized` para credenciales invalidas.

## 9) Recomendaciones de Endurecimiento

- Firmar JWT y validar firma.
- Rotar y proteger secreto/llaves en variables de entorno o vault.
- Estandarizar rutas en ingles (`/api/wastes`, `/api/reports`, etc.).
- Agregar rate limiting para login.
- Agregar auditoria de accesos y eventos de seguridad.
