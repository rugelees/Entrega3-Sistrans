# Guía de Pruebas - Entrega 3 (MongoDB)

Esta guía detalla cómo verificar las funcionalidades implementadas en la **Entrega 3**, enfocada en la migración a MongoDB y el uso de agregaciones avanzadas.

---

## 1. Preparación del Entorno

### Limpieza y Datos Iniciales

Para garantizar pruebas limpias, se recomienda reiniciar los datos antes de comenzar.

1. **Detener la aplicación** (si está corriendo).
2. **Ejecutar el script de limpieza**:
   ```bash
   mongosh sistrans borrar_datos.js
   ```
   *(Esto borrará todas las colecciones de la base de datos `sistrans`)*.
3. **Iniciar la aplicación**:
   - Al arrancar, el sistema detectará la base de datos vacía y creará automáticamente:
     - 3 Ciudades
     - 1 Conductor de prueba
     - 1 Pasajero de prueba
     - Puntos de trayecto base

---

## 2. Pruebas de Requisitos Funcionales (RF)

### RF1 - Registrar Usuario Pasajero

1. Navega a **Usuario de Servicios** (`/rf/usuario-servicio`).
2. Ingresa los datos:
   - **Cédula**: `3001`
   - **Nombre**: `Carlos Pasajero`
   - **Correo**: `carlos@mail.com`
   - **Celular**: `3101112233`
   - **Datos Tarjeta**: (Opcional, pero recomendado para pruebas completas)
3. Haz clic en **"Registrar Usuario"**.
4. **Verificación**: Mensaje de éxito.

### RF2 - Registrar Usuario Conductor

1. Navega a **Usuario Conductor** (`/rf/usuario-conductor`).
2. Ingresa los datos:
   - **Cédula**: `4001`
   - **Nombre**: `Ana Conductora`
   - **Correo**: `ana@mail.com`
   - **Celular**: `3201112233`
   - **Licencia**: `LIC-4001`
3. Haz clic en **"Registrar Conductor"**.
4. **Verificación**: Mensaje de éxito.

### RF3 - Registrar Vehículo

1. Navega a **Registrar Vehículo** (`/rf/vehiculo`).
2. Ingresa los datos:
   - **Placa**: `NUE-123`
   - **Modelo**: `2023`
   - **Marca**: `Mazda`
   - **Tipo**: `Automovil`
   - **Cédula Dueño**: `4001` (La cédula del conductor creado en RF2)
3. Haz clic en **"Registrar Vehículo"**.
4. **Verificación**: Mensaje de éxito.

### RF4 - Registrar Disponibilidad

1. Navega a **Registrar Disponibilidad** (`/rf/disponibilidad`).
2. Ingresa los datos:
   - **Hora Inicio**: `08:00`
   - **Hora Fin**: `18:00`
   - **Cédula Conductor**: `4001`
   - **Placa Vehículo**: `NUE-123`
3. Haz clic en **"Registrar Disponibilidad"**.
4. **Verificación**: Mensaje de éxito.

### RF5 - Modificar Disponibilidad

1. Navega a **Modificar Disponibilidad** (`/rf/disponibilidad/modificar`).
2. Ingresa el **ID de Disponibilidad** (obtenido en RF4).
3. Cambia la **Hora Fin** a `20:00`.
4. Haz clic en **"Modificar Disponibilidad"**.
5. **Verificación**: Mensaje de éxito.

### RF6 - Solicitar Servicio

1. Navega a **Solicitar Servicio** (`/rf/servicio`).
2. Ingresa los datos:
   - **Cédula Solicitante**: `2001` (Pasajero de prueba)
   - **Cédula Conductor**: Dejar vacío (se asigna automáticamente)
   - **Tipo**: `TRANSPORTE_PASAJEROS`
   - **Ciudad**: `Bogotá`
   - **Dirección Partida**: `Calle 123`
   - **Coordenadas**: `4.60,-74.08` (Centro)
   - **Dirección Destino**: `Calle 85`
   - **Coordenadas**: `4.67,-74.05` (Zona T)
3. Haz clic en **"Solicitar Servicio"**.
4. **Verificación**:
   - Se debe mostrar un mensaje de éxito.
   - El servicio debe aparecer en la base de datos con estado "Activo".

### RF7 - Finalizar Servicio (Cálculo de Costos)

1. Navega a **Finalizar Servicio** (`/rf/servicio/finalizar`).
2. Busca el ID del servicio creado (ej. `201`).
3. Haz clic en **"Finalizar"**.
4. **Verificación**:
   - El sistema calcula automáticamente la distancia usando la fórmula de Haversine (aprox. 8-9 km entre las coordenadas de ejemplo).
   - El costo se calcula automáticamente según la distancia y el tipo de servicio.
   - El conductor queda libre nuevamente.

---

## 3. Pruebas de Consultas Avanzadas (RFC)

### RFC1 - Historial de Servicios

Esta consulta utiliza agregaciones para unir datos de servicios, conductores y vehículos.

1. Navega a **Consultas -> Historial de Servicios**.
2. Ingresa:
   - **Cédula Conductor**: `1001` (o la cédula asignada en el RF8)
   - **Límite**: `10`
3. **Resultado Esperado**:
   - Lista de servicios realizados por ese conductor.
   - Debe mostrar el **ID del Servicio**, Fecha, Costo, y Placa del Vehículo.

### RFC2 - Top Conductores

Esta consulta utiliza agregaciones para contar servicios por conductor y ordenarlos.

1. Navega a **Consultas -> Top Conductores**.
2. Ingresa **Límite**: `20`.
3. **Resultado Esperado**:
   - Tabla con los conductores que más servicios han realizado.
   - Debe mostrar Nombre, Correo y Total de Servicios.

### RFC3 - Uso del Servicio

Esta consulta agrupa servicios por tipo y nivel, calculando porcentajes.

1. Navega a **Consultas -> Uso del Servicio**.
2. Ingresa un rango de fechas amplio (ej. mes actual).
3. **Resultado Esperado**:
   - Tabla estadística agrupada por **Tipo y Nivel** (ej. `TRANSPORTE_PASAJEROS - CONFORT`).
   - Columna con el **Número de Viajes**.
   - Columna con el **Porcentaje del Total**.
   - Los resultados deben estar ordenados del más usado al menos usado.

---

## 4. Verificación Técnica (MongoDB)

Para verificar que los datos se están guardando correctamente en Mongo:

1. Abrir **MongoDB Compass** o `mongosh`.
2. Conectar a la base de datos `sistrans`.
3. Verificar las colecciones:
   - `servicios`: Debe contener documentos con `puntoPartida` y `puntosDestino` como objetos embebidos.
   - `usuarios`: Debe contener conductores y pasajeros.
   - `puntos`: Debe contener los puntos geográficos.

---