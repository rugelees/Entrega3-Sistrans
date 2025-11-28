# Proyecto ALPESCAB - Sistema de Transporte (Entrega 3)

Sistema de gestión de servicios de transporte desarrollado con **Spring Boot** y **MongoDB**, implementando persistencia políglota y consultas avanzadas con agregaciones.

---

##  Objetivos de la Entrega 3

Esta entrega se enfoca en la **migración a NoSQL (MongoDB)** y la implementación de consultas analíticas complejas:

1. **Persistencia en MongoDB**: Migración completa del modelo de datos a documentos en MongoDB.
2. **Consultas con Agregaciones**: Implementación de RFCs complejos usando el Framework de Agregación de Mongo.
   - **RFC1**: Historial de servicios con lookup de conductores.
   - **RFC2**: Top 20 conductores con más servicios.
   - **RFC3**: Estadísticas de uso por tipo y nivel de servicio.
3. **Automatización**: Cálculo automático de costos y distancias (Haversine) al finalizar servicios.
4. **Interfaz Gráfica (10%)**: Interfaz web actualizada para interactuar con el sistema NoSQL.

---

##  Configuración Inicial

### 1. Clonar o descargar el proyecto

```bash
git clone <url-del-repositorio>
```

### 2. Configurar conexión a MongoDB

Edita el archivo `src/main/resources/application.properties`:

```properties
spring.data.mongodb.uri=mongodb+srv://<usuario>:<password>@<cluster>.mongodb.net/sistrans?retryWrites=true&w=majority
spring.data.mongodb.database=sistrans
```

---

##  Estructura del Proyecto

```
├── docs/
│   ├── GUIA-PRUEBAS-ENTREGA3.md # Guía completa de pruebas para Entrega 3
│   └── [otros archivos]
├── src/
│   └── main/
│       ├── java/com/sistrans/
│       │   ├── entity/          # Documentos (@Document)
│       │   ├── repository/      # Repositorios Mongo (MongoRepository + Aggregations)
│       │   ├── service/         # Lógica de negocio
│       │   └── controller/      # Controladores Web
│       └── resources/
│           ├── templates/       # Vistas Thymeleaf
│           └── application.properties
├── borrar_datos.js              # Script para limpiar la base de datos
└── pom.xml
```

---

##  Gestión de Datos

### Limpieza y Reinicio de Datos

Para facilitar las pruebas, el sistema incluye un mecanismo de **población automática** de datos al iniciar si la base de datos está vacía.

Para **reiniciar** los datos a su estado original:

1. **Ejecutar el script de limpieza:**
   ```bash
   mongosh sistrans borrar_datos.js
   ```
   *(Asegúrate de tener instalado `mongosh` o ejecuta los comandos del script en tu cliente Mongo preferido)*.

2. **Reiniciar la aplicación Spring Boot:**
   Al iniciar, la clase `DataLoader` detectará que las colecciones están vacías y creará automáticamente:
   - Ciudades (Bogotá, Medellín, Cali)
   - Puntos de trayecto base
   - 1 Conductor de prueba (Juan Perez)
   - 1 Pasajero de prueba (Maria Lopez)

---

## Ejecución de la Aplicación

1. Abre el proyecto en tu IDE (VS Code, IntelliJ, Eclipse).
2. Ejecuta la clase `SistransApplication.java`.
3. Accede a la interfaz web en: **http://localhost:8080**

---

##  Funcionalidades Principales de Entrega 3

### 1. Consultas Avanzadas (RFCs)

- **RFC1 - Historial de Servicios**: Muestra el historial detallado de un conductor, incluyendo información cruzada de usuarios y vehículos.
- **RFC2 - Top Conductores**: Identifica los 20 conductores más activos usando agregaciones para contar y ordenar servicios.
- **RFC3 - Uso del Servicio**: Genera estadísticas de uso agrupadas por **Tipo de Servicio** y **Nivel** (ej. "TRANSPORTE_PASAJEROS - CONFORT"), calculando porcentajes del total.

### 2. Automatización de Servicios

- **Cálculo de Distancia**: Implementación de la fórmula de Haversine para calcular la distancia real entre coordenadas (lat/long).
- **Cálculo de Costos**: El sistema calcula automáticamente el costo final basándose en la distancia, el tipo de servicio y sus recargos (ej. nivel de confort, peso de carga, restaurante gourmet).

### 3. Persistencia NoSQL

- Uso de **Colecciones** en lugar de Tablas.
- Documentos embebidos para **Puntos de Trayecto**.
- Referencias manuales para relaciones entre Usuarios y Servicios.

---

##  Guía de Pruebas

**Consulta la guía completa de pruebas**: `docs/GUIA-PRUEBAS-ENTREGA3.md`

Esta guía incluye pasos detallados para verificar:
1. Creación y finalización automática de servicios.
2. Ejecución y validación de los reportes RFC1, RFC2 y RFC3.
### 4. Requisitos Funcionales (RFs)

- **RF1**: Registrar Usuario Pasajero.
- **RF2**: Registrar Usuario Conductor.
- **RF3**: Registrar Vehículo.
- **RF4**: Registrar Disponibilidad.
- **RF5**: Modificar Disponibilidad.
- **RF6**: Solicitar Servicio (con asignación automática).
- **RF7**: Finalizar Servicio (con cálculo automático).

---

##  Licencia

Este proyecto es parte del curso de **Sistemas Transaccionales - Universidad de los Andes**
