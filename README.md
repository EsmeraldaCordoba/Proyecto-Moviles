# NutriStatus

Idea de Proyecto: Sistema de Gestión de Citas y Progreso Nutricional

Integrantes: Esmeralda Gonzalez Cordoba y Brandon Conejo Quirós

## Descripción del Proyecto
NutriStatus es una aplicación móvil diseñada para facilitar la interacción entre pacientes y nutricionistas. El sistema permite a los pacientes gestionar de forma autónoma sus citas médicas y mantener un registro visual de su plan alimentario.

## Funcionalidades Implementadas
- **Base de Datos (Room DB)**: Integración de base de datos SQLite local para la persistencia de citas (NutriStatusDatabase, AppointmentDao, RoomAppointmentRepository).
- **CRUD Completo de Citas**: 
  - **Crear (Create)**: Agendar nuevas citas con selectores dinámicos de doctores y especialidades.
  - **Leer (Read)**: Visualizar citas registradas filtradas en tiempo real u observadas mediante StateFlow reactivo.
  - **Actualizar (Update)**: Editar citas existentes con campos precargados.
  - **Eliminar (Delete)**: Remover/cancelar citas.
  
- **Ventanas de Confirmación (Dialogs)**: Mensajes emergentes (AlertDialog) que solicitan confirmación al usuario al actualizar o eliminar información.
- **Funcionalidad de Búsqueda**: Búsqueda en tiempo real en las citas registradas para encontrar rápidamente registros y acceder al modo de edición/eliminación.
- **Ubicación de la Clínica**: Módulo de ubicación que muestra los detalles de la clínica utilizando la arquitectura ViewModel y Repository.
- **Cero Datos Hardcoded**: Todos los textos, opciones, especialidades, doctores e información de la clínica están externalizados utilizando recursos de cadenas y arreglos de cadenas.
- **Código en Inglés**: Todo el código fuente, identificadores, comentarios, recursos de cadenas y documentación técnica están escritos en inglés según los requerimientos.

## Funcionalidades que no alcanzamos a implementar

- Integración con API de backend.
- Puntero exacto de la ubicación de la clínica, ya que es una clínica ficticia.

(VIDEO DEL PROYECTO)-----------------------------------------------------------------------------------
https://youtu.be/eue1CO5hDnE
