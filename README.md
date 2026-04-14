# Sistema de Gestión de Parking

Este proyecto es un sistema de gestión de parking desarrollado en Java que permite controlar:

- Entrada y salida de vehículos
- Registro de estancias
- Gestión de vehículos según su categoría
- Cálculo de tarifas de estacionamiento
- Generación de informes de pagos
- Persistencia de datos mediante archivos CSV

## Funcionalidades

### Gestión de vehículos
- Registro de entrada de vehículos al parking
- Registro de salida de vehículos al parking
- Control de vehículos actualmente estacionados

### Tipos de vehículos 
- Vehículo Oficial: registra las estancias
- Vehículo Residente: acumula tiempo y genera coste
- Vehículo No Residente: pago por uso puntual

### Informes
- Informe de pagos de residentes
- Cálculo de tiempo total estacionado
  - Estancias históricas
  - Estancia actual (si el vehículo está dentro)

### Persistencia mediante CSV

El sistema guarda y carga datos desde:

- ListaVehiculosOficiales.csv
- ListaVehiculosResidentes.csv
- VehiculosAparcados.csv
- RegistroEstancias.csv


## Futuras mejoras
- Optimizar búsquedas
- Mejorar cálculo de tiempos
- Manejar los datos de los vehículos y los registros mediante una base de datos
  - Guardado automático para evitar pérdida de datos 
- Diseñar una interfaz gráfica
- Mejorar informes (total recaudado, histórico mensual, soporte a diferentes tipos de archivos, etc.)
