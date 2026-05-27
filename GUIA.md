# Guía Completa — API Farmacia ITQ

## ¿Qué es este proyecto?

Este proyecto es una **API REST** para la gestión de una farmacia. Permite registrar, consultar, actualizar y eliminar tres tipos de datos:

- **Medicamentos** — inventario de la farmacia
- **Empleados** — personal que trabaja en la farmacia
- **Ventas** — registro de transacciones realizadas

Una **API REST** es como un mesero en un restaurante: tú haces un pedido (una petición HTTP), él lo lleva a la cocina (el servidor), y te regresa el resultado (la respuesta en formato JSON). Todo se hace a través de peticiones desde una herramienta como **Postman**.

---

## Tecnologías utilizadas (explicadas en términos simples)

| Tecnología | ¿Qué hace? |
|---|---|
| **Quarkus** | Es el "motor" del servidor. Recibe las peticiones HTTP y sabe qué hacer con cada una. |
| **MySQL** | Es la base de datos donde se guardan todos los datos (medicamentos, empleados, ventas). |
| **Docker** | Es como una caja que contiene todo lo necesario para que el proyecto funcione, sin importar qué computadora se use. |
| **Docker Compose** | Es el archivo de instrucciones que le dice a Docker qué cajas levantar y en qué orden. |
| **Postman** | Es la herramienta desde donde se envían las peticiones a la API para probarla. |

---

## Lo que necesitas tener instalado

Solo necesitas **una sola herramienta**:

### Docker Desktop
Docker Desktop incluye todo lo necesario (Docker + Docker Compose).

1. Ve a [https://www.docker.com/products/docker-desktop](https://www.docker.com/products/docker-desktop)
2. Descarga la versión para tu sistema operativo (Windows, Mac o Linux)
3. Instálalo y ábrelo — asegúrate de que el ícono de Docker en la barra de tareas esté activo (sin error)

> No necesitas instalar Java, Maven, MySQL ni nada más.

---

## Archivos que necesitas descargar

Solo dos cosas:

```
FARMACY-FINAL/
├── docker-compose.yml     <- el archivo que levanta todo
└── init-scripts/
    └── 01-create-table.sql  <- crea las tablas y datos iniciales
```

La carpeta `init-scripts` debe estar en el mismo lugar que el `docker-compose.yml`.

---

## Cómo levantar el proyecto (paso a paso)

### Paso 1 — Abrir una terminal

- **Windows**: presiona `Win + R`, escribe `cmd` y presiona Enter. O busca "PowerShell" en el menú inicio.
- **Mac/Linux**: abre la aplicación "Terminal".

### Paso 2 — Navegar a la carpeta donde descargaste los archivos

```
cd ruta/a/tu/carpeta/FARMACY-FINAL
```

Por ejemplo, si descargaste en Documentos:
```
cd C:\Users\TuUsuario\Documents\FARMACY-FINAL
```

### Paso 3 — Levantar los contenedores

```
docker compose up
```

La primera vez que se ejecuta, Docker descarga las imágenes necesarias desde internet. Esto puede tardar **2 a 5 minutos** dependiendo de tu conexión.

Verás mensajes en la terminal. Cuando aparezca algo similar a esto, ya está listo:

```
farmacia-app  | Listening on: http://0.0.0.0:8080
```

> **Importante:** no cierres la terminal mientras uses la API. El servidor corre ahí.

### Paso 4 — Verificar que funciona

Abre tu navegador y ve a:

```
http://localhost:8080/q/health
```

Debes ver una respuesta JSON con `"status": "UP"`. Eso confirma que todo está corriendo.

### Paso 5 — Detener el proyecto cuando termines

En la misma terminal, presiona `Ctrl + C`, luego ejecuta:

```
docker compose down
```

---

## Cómo usar la API con Postman

### Instalar Postman

Descárgalo gratis desde [https://www.postman.com/downloads](https://www.postman.com/downloads).

### Conceptos básicos de Postman

Antes de hacer peticiones, debes saber:

- **Método HTTP**: indica qué tipo de acción quieres hacer
  - `GET` — consultar datos
  - `POST` — crear un registro nuevo
  - `PATCH` — actualizar un registro existente
  - `DELETE` — eliminar un registro

- **URL**: la dirección del recurso que quieres operar. Siempre empieza con `http://localhost:8080/api/v1/`

- **Body (cuerpo)**: los datos que envías al crear o actualizar. Se selecciona `raw` → `JSON` en Postman.

- **Headers**: en todas las peticiones `POST` y `PATCH` debes agregar:
  - `Content-Type: application/json`

---

## Endpoints disponibles

### Base URL: `http://localhost:8080/api/v1`

---

### Medicamentos `/medications`

> Los IDs de medicamentos **deben iniciar con `med-`** (ejemplo: `med-001`, `med-100`)

#### Crear medicamento
```
Método: POST
URL: http://localhost:8080/api/v1/medications
```
Body (JSON):
```json
{
  "medicationID": "med-003",
  "medicationName": "Amoxicilina",
  "content": 250,
  "price": 85.00,
  "expirationDate": "2028-03-15",
  "inStock": true
}
```
Campos obligatorios: `medicationID`, `medicationName`

Respuesta exitosa: código `201 Created`

---

#### Consultar todos los medicamentos
```
Método: GET
URL: http://localhost:8080/api/v1/medications
```
Filtros opcionales:
```
http://localhost:8080/api/v1/medications?nombre=Para       <- busca por nombre
http://localhost:8080/api/v1/medications?caducados=true    <- solo medicamentos caducados
```

---

#### Consultar un medicamento por ID
```
Método: GET
URL: http://localhost:8080/api/v1/medications/med-001
```

---

#### Actualizar medicamento
```
Método: PATCH
URL: http://localhost:8080/api/v1/medications/med-001
```
Body (JSON) — solo envía los campos que quieres cambiar:
```json
{
  "price": 130.00,
  "expirationDate": "2029-01-01"
}
```

---

#### Eliminar medicamento
```
Método: DELETE
URL: http://localhost:8080/api/v1/medications/med-001
```

---

### Empleados `/employees`

> Los IDs de empleados **deben iniciar con `emp-`** (ejemplo: `emp-001`)

#### Crear empleado
```
Método: POST
URL: http://localhost:8080/api/v1/employees
```
Body (JSON):
```json
{
  "employeeID": "emp-003",
  "employeeName": "Ana Torres",
  "position": "cajero",
  "shift": "vespertino",
  "phone": "4429876543",
  "hireDate": "2026-01-20"
}
```
Campos obligatorios: `employeeID`, `employeeName`

Valores válidos para `position`: `farmaceutico` | `cajero` | `almacenista` | `gerente`

Valores válidos para `shift`: `matutino` | `vespertino` | `nocturno`

---

#### Consultar todos los empleados
```
Método: GET
URL: http://localhost:8080/api/v1/employees
```
Filtro opcional:
```
http://localhost:8080/api/v1/employees?nombre=Juan
```

---

#### Consultar un empleado por ID
```
Método: GET
URL: http://localhost:8080/api/v1/employees/emp-001
```

---

#### Actualizar empleado
```
Método: PATCH
URL: http://localhost:8080/api/v1/employees/emp-001
```
Body (JSON):
```json
{
  "shift": "nocturno"
}
```

---

#### Eliminar empleado
```
Método: DELETE
URL: http://localhost:8080/api/v1/employees/emp-001
```

---

### Ventas `/sales`

> Los IDs de ventas **deben iniciar con `sale-`** (ejemplo: `sale-001`)

#### Registrar venta
```
Método: POST
URL: http://localhost:8080/api/v1/sales
```
Body (JSON):
```json
{
  "saleId": "sale-002",
  "saleDate": "2026-05-26",
  "paymentMethod": "tarjeta",
  "type": "mostrador",
  "quantity": 3,
  "employeeId": "emp-001",
  "clientId": "cli-001"
}
```
Campos obligatorios: `saleId`, `saleDate`, `paymentMethod`, `quantity`, `employeeId`, `clientId`

Valores válidos para `paymentMethod`: `efectivo` | `tarjeta` | `transferencia`

---

#### Consultar todas las ventas
```
Método: GET
URL: http://localhost:8080/api/v1/sales
```
Filtro opcional:
```
http://localhost:8080/api/v1/sales?empleado=emp-001
```

---

#### Consultar una venta por ID
```
Método: GET
URL: http://localhost:8080/api/v1/sales/sale-001
```

---

#### Actualizar venta
```
Método: PATCH
URL: http://localhost:8080/api/v1/sales/sale-001
```
Body (JSON):
```json
{
  "paymentMethod": "efectivo",
  "quantity": 5
}
```

---

#### Eliminar venta
```
Método: DELETE
URL: http://localhost:8080/api/v1/sales/sale-001
```

---

## Datos precargados

La base de datos inicia con los siguientes datos de prueba listos para usar:

**Medicamentos:**
| ID | Nombre | Precio |
|---|---|---|
| med-001 | Paracetamol | $120.00 |
| med-002 | Ibuprofeno | $95.50 |

**Empleados:**
| ID | Nombre | Puesto | Turno |
|---|---|---|---|
| emp-001 | Juan Perez | farmaceutico | matutino |
| emp-002 | Maria Lopez | cajero | vespertino |

**Clientes:**
| ID | Nombre |
|---|---|
| cli-001 | Carlos Ramirez |

**Ventas:**
| ID | Fecha | Método de pago | Empleado |
|---|---|---|---|
| sale-001 | 2026-05-14 | efectivo | emp-001 |

---

## Códigos de respuesta HTTP

| Código | Significado |
|---|---|
| `200 OK` | La petición fue exitosa |
| `201 Created` | El registro fue creado exitosamente |
| `400 Bad Request` | Los datos enviados son incorrectos o faltan campos obligatorios |
| `404 Not Found` | El registro buscado no existe |
| `409 Conflict` | Ya existe un registro con ese ID |
| `500 Internal Server Error` | Error interno del servidor |

---

## Solución de errores comunes

### Error: `ECONNREFUSED 127.0.0.1:8080`
**Causa:** Los contenedores no están corriendo o la app no terminó de iniciar.

**Solución:**
1. Verifica que Docker Desktop esté abierto y activo
2. Ejecuta `docker compose ps` para ver el estado de los contenedores
3. Si el contenedor `farmacia-app` no aparece, asegúrate de tener el `docker-compose.yml` correcto (con ambos servicios: `app` y `mysql`)
4. Si aparece pero con estado `exited`, ejecuta: `docker compose restart app`

---

### Error: solo se levanta MySQL, no la app
**Causa:** El archivo `docker-compose.yml` es una versión desactualizada que solo tiene el servicio `mysql`.

**Solución:** Reemplaza el `docker-compose.yml` con la versión más reciente que incluye el servicio `app`.

---

### Error: `409 Conflict` al crear un registro
**Causa:** Ya existe un registro con el mismo ID.

**Solución:** Usa un ID diferente. Por ejemplo, si `med-001` ya existe, usa `med-003`.

---

### Error: `400 Bad Request`
**Causa:** Falta un campo obligatorio o el valor de un campo no es válido (por ejemplo, usar `"turno": "noche"` en lugar de `"shift": "nocturno"`).

**Solución:** Revisa que el JSON tenga todos los campos requeridos y que los valores de enumeraciones usen exactamente los valores permitidos.

---

## Arquitectura del proyecto (cómo fluye una petición)

```
Postman
   │
   │  Petición HTTP (POST, GET, PATCH, DELETE)
   ▼
Puerto 8080
   │
   ▼
Contenedor farmacia-app (Quarkus)
   │  Valida los datos
   │  Procesa la lógica
   ▼
Contenedor farmacia-mysql (MySQL)
   │  Guarda o consulta los datos
   ▼
Respuesta JSON  ──────────────────► Postman
```

Los dos contenedores están conectados en una red privada de Docker llamada `farmacia-network`. Desde fuera solo es accesible el puerto `8080` de la app.
