# AUTENTICACION — registro de usuarios (HU-1)

Servicio sencillo para registrar y administrar solicitantes desde una pantalla web y una API REST.

La ruta `GET /` muestra el formulario y la lista de usuarios. Desde la lista se pueden editar o eliminar registros.

## Ejecutar

Se necesita Java 17 o superior. Maven Wrapper descarga Maven automáticamente la primera vez. Desde esta carpeta:

```bash
cd .\autenticacion
```

En Windows PowerShell, usa el archivo del wrapper de Windows:

```powershell
.\mvnw.cmd spring-boot:run
```

La base de datos H2 se guarda en el archivo local `usuarios_db.mv.db` y conserva los registros al reiniciar el servicio.

## Ejemplo de solicitud

```bash
curl -X POST http://localhost:8080/api/v1/usuarios \
  -H 'Content-Type: application/json' \
  -d '{
    "nombres": "Ana María",
    "apellidos": "Pérez Gómez",
    "fecha_nacimiento": "1995-04-20",
    "direccion": "Calle 10 # 5-20",
    "telefono": "3001234567",
    "correo_electronico": "ana@example.com",
    "salario_base": 3500000
  }'
```

`nombres`, `apellidos`, `correo_electronico` y `salario_base` son obligatorios. La fecha debe usar `AAAA-MM-DD`; la dirección, el teléfono y la fecha pueden omitirse según los criterios escritos en la historia.

El rango del salario se implementó aceptando ambos extremos: de 0 a 15.000.000 inclusive.

## Operaciones de la API

| Método | Ruta | Qué hace |
| --- | --- | --- |
| `POST` | `/api/v1/usuarios` | Registra un usuario |
| `GET` | `/api/v1/usuarios` | Lista los usuarios registrados |
| `GET` | `/api/v1/usuarios/{id}` | Consulta un usuario por su número |
| `PUT` | `/api/v1/usuarios/{id}` | Actualiza los datos de un usuario |
| `DELETE` | `/api/v1/usuarios/{id}` | Elimina un usuario |

Para editar, `PUT` recibe el mismo JSON del ejemplo de registro. El correo sigue siendo único. Si el número solicitado no existe, la API responde `404`; si el correo ya pertenece a otro usuario, responde `409`.
