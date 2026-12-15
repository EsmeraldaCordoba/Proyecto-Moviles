# NutriStatus

Idea de Proyecto: Sistema de Gestión de Citas y Progreso Nutricional

Integrantes: Esmeralda Gonzalez Cordoba y Brandon Conejo Quirós

## Descripción del Proyecto
NutriStatus es una aplicación móvil diseñada para facilitar la interacción entre pacientes y nutricionistas. El sistema permite a los pacientes gestionar de forma autónoma sus citas médicas y mantener un registro visual de su plan alimentario y progreso. El objetivo es optimizar el tiempo de consulta y ofrecer un seguimiento cercano del progreso del paciente mediante un registro fotográfico y control de agenda.

## Funcionalidades principales propuestas al iniciar el proyecto:

- **CRUD**: Creación, lectura, actualización y eliminación de citas nutricionales (agendar, ver historial, reprogramar fecha/hora y cancelar cita).

- **Lista con filtros personalizados**: Visualización del historial de citas con la opción de filtrar por estado (Pendientes, Completadas, Canceladas) o filtrar el directorio de especialistas por enfoque (Nutrición Deportiva, Control de Peso, Nutrición Funcional para el Equilibrio Hormonal).

- **Acceso a cámara o galería**: El paciente puede tomar fotografías de sus platillos diarios o subir fotos de su progreso físico desde la galería para que el nutricionista las evalúe en la siguiente consulta.

- **Dialog**: Ventanas emergentes de confirmación, por ejemplo: "¿Está seguro que desea cancelar su cita con menos de 24 horas de antelación?" o "Cita agendada exitosamente".

- **Mapa**: Una vista interactiva que muestre la ubicación exacta de la clínica para que los pacientes puedan trazar su ruta de llegada.


## Funcionalidades Implementadas en la Tarea 6

### Módulo de Citas y Ubicación
- **Base de Datos (Room DB - Citas)**: Integración de base de datos SQLite local para la persistencia de citas (`NutriStatusDatabase`, `AppointmentDao`, `RoomAppointmentRepository`).
- **CRUD Completo de Citas**: 
  - **Crear (Create)**: Agendar nuevas citas con selectores dinámicos de doctores, especialidades y horarios basados en la disponibilidad del médico.
  - **Leer (Read)**: Visualizar citas registradas filtradas en tiempo real u observadas mediante StateFlow reactivo.
  - **Actualizar (Update)**: Editar citas existentes con campos precargados.
  - **Eliminar (Delete)**: Remover/cancelar citas.
- **Selectores Interactivos**: Selector de fecha nativo (`DatePickerDialog`) y selector de horarios por especialista (`Spinner`).
- **Ventanas de Confirmación (Dialogs)**: Mensajes emergentes (`AlertDialog`) que solicitan confirmación al usuario al actualizar o eliminar información.
- **Funcionalidad de Búsqueda**: Búsqueda en tiempo real en las citas registradas para encontrar rápidamente registros y acceder al modo de edición/eliminación.
- **Ubicación de la Clínica**: Módulo de ubicación con detalles de la sucursal principal e integración con enlace externo a Google Maps.
- **Cero Datos Hardcoded**: Todos los textos, opciones, especialidades, doctores e información están externalizados en recursos de cadenas y arreglos.
- **Código en Inglés**: Todo el código fuente, identificadores, comentarios y recursos están escritos en inglés según los requerimientos brindados por el profesor.

### Módulo de Diario Nutricional
- **Base de Datos (Room DB - Diario)**: Migración del diario nutricional a la base de datos local SQLite con Room (`NutritionalEntryEntity`, `NutritionalEntryDao`, `RoomNutritionalDiaryRepository`).
- **CRUD Completo de Diario Nutricional**: 
  - **Crear (Create)**: Agregar nuevas entradas al diario con título, descripción, fecha y registro fotográfico (cámara o galería).
  - **Leer (Read)**: Visualizar el historial de entradas del diario en tiempo real con soporte de búsqueda.
  - **Actualizar (Update)**: Editar las entradas del diario con confirmación por diálogo.
  - **Eliminar (Delete)**: Eliminar entradas del diario con confirmación por diálogo.

## Funcionalidades que no alcanzamos a implementar
- Análisis avanzado de gráficos de progreso nutricional y notificaciones push.
- Integración con API de backend.
- Puntero exacto de la ubicación de la clínica, ya que es una clínica ficticia.
#
(VIDEO DEL PROYECTO):

https://youtu.be/eue1CO5hDnE
#