# LuxMotos Móvil (Android – Kotlin + Jetpack Compose)

App móvil de **LuxMotos**: consulta y gestión del inventario, productos, categorías,
proveedores, clientes y movimientos de stock de la tienda de motos. Toda operación de datos
pasa por el **backend FastAPI** (repositorio aparte) que guarda en la base de datos.

## Módulos (7)

| # | Módulo | Qué hace |
|---|--------|----------|
| 1 | Autenticación y perfil | Iniciar sesión, registrarse, ver el perfil y cerrar sesión |
| 2 | Panel | Indicadores del negocio (productos, stock bajo, ventas del mes…) |
| 3 | Productos | CRUD de productos, búsqueda y estado de stock |
| 4 | Categorías | CRUD de categorías |
| 5 | Proveedores | CRUD de proveedores |
| 6 | Clientes | CRUD de clientes e historial de compras |
| 7 | Inventario | Existencias, historial y registro de entradas/salidas |

## Cómo ejecutarla

1. Abrir Android Studio (Ladybug o superior) → **Open** → elegir esta carpeta `LuxMotosMovil`.
2. Esperar a que Gradle sincronice (necesita internet la primera vez).
3. Conectar un celular con depuración USB o crear un emulador (API 24 o superior).
4. Pulsar **Run ▶**.

> Si el backend está publicado en Render (plan gratis) y lleva un rato sin usarse, la **primera
> petición tarda hasta ~1 minuto** en despertar. La app lo avisa en pantalla; basta con esperar.

## Servidor (backend)

La app necesita el backend **LuxMotos Móvil** (repositorio aparte: `luxmotos-movil-backend`).
Primero arráncalo siguiendo su README (`uvicorn app.main:app --host 0.0.0.0 --port 8000`).

La dirección está en un solo lugar: `di/NetworkModule.kt` → `URL_BASE`:

| Dónde corre la app | Valor de `URL_BASE` |
|--------------------|---------------------|
| Emulador de Android Studio | `http://10.0.2.2:8000/` (ya configurado) |
| Celular real (misma WiFi que el PC) | `http://IP_DE_TU_PC:8000/` |
| Backend publicado en internet | `https://tu-backend.onrender.com/` |

> `usesCleartextTraffic` está activo en el manifiesto para poder usar `http://` en desarrollo.
> Con un backend publicado con `https` ya no hace falta.

## Cuentas de prueba

| Rol | Correo | Contraseña |
|-----|--------|-----------|
| ADMINISTRADOR (puede eliminar) | `admin@luxmotos.com` | `Admin123*` |
| EMPLEADO (no puede eliminar) | `empleado@luxmotos.com` | `Empleado123*` |

(Se crean automáticamente al arrancar el backend por primera vez.)

## Estructura (misma organización de ServiciosCampus)

```
app/src/main/java/co/edu/iub/luxmotosmovil/
├── MainActivity.kt, LuxMotosMovilApplication.kt
├── data/
│   ├── SessionManager.kt        token y usuario de la sesión
│   ├── remote/                  interfaces Retrofit (*Api), AuthInterceptor, ApiCall (llamar)
│   │   ├── dto/                 respuestas del backend + toDomain()
│   │   └── request/             cuerpos que se envían + toRequest()
│   └── repository/              implementaciones (*RepositoryImpl)
├── di/                          NetworkModule (Retrofit/OkHttp) y RepositoryModule (Hilt)
├── domain/
│   ├── model/                   Producto, Categoria… y las reglas de negocio (Reglas*.kt)
│   └── repository/              interfaces + LuxMotosException.kt (errores propios)
├── navigation/                  AppNavigation.kt (Rutas + NavHost) y SesionViewModel
└── ui/
    ├── theme/
    ├── components/              tarjetas (*Card), EstadoPantalla, Formulario, Selector…
    ├── inicio/                  menú principal
    ├── autenticacion/{login,registro,perfil}
    ├── panel/
    ├── productos/{lista,detalle,formulario}
    ├── categorias/{lista,formulario}
    ├── proveedores/{lista,formulario}
    ├── clientes/{lista,formulario,historial}
    └── inventario/{existencias,historial,movimiento}
```

Cada pantalla tiene su carpeta con cuatro archivos:

| Archivo | Responsabilidad |
|---------|-----------------|
| `XRoute.kt` | Obtiene el ViewModel con Hilt, lee el estado y conecta la navegación |
| `XScreen.kt` | Solo dibuja la interfaz (recibe estado y callbacks) |
| `XUiState.kt` | Data class con todo lo que muestra la pantalla |
| `XViewModel.kt` | Lógica de la pantalla, llama a los repositorios del dominio |

## Flujo de una acción (ejemplo: registrar una salida de inventario)

`MovimientoScreen` (botón Registrar) → `MovimientoViewModel.registrar()` → valida la regla
(*no sacar más de lo que hay*, `NuevoMovimiento.validar()` en `domain/model/ReglasMovimiento.kt`) →
`InventarioRepository.registrar()` → `InventarioRepositoryImpl` → `InventarioApi`
(Retrofit, `POST inventario/movimientos`) → backend FastAPI → base de datos → respuesta →
el ViewModel marca `registrado` → `MovimientoRoute` navega atrás y el historial se recarga.

## Manejo de errores

`data/remote/ApiCall.kt` (`llamar`) convierte cualquier fallo en una excepción propia:
`SinConexionException`, `ApiException` (con el `detail` que manda FastAPI) o
`RespuestaInvalidaException`. Las reglas de negocio lanzan `ValidacionException`.
Si el servidor responde 401 con una sesión abierta, la app vuelve al login.

## Contrato con el backend

Los nombres de campos JSON están en `data/remote/dto/` y `data/remote/request/`, y las rutas en
las interfaces `data/remote/*Api.kt`. Coinciden con el backend `luxmotos-movil-backend`.
