# 🏢 Sistema de Gestión de Visitantes

Una aplicación Android moderna para la gestión y control de visitantes en edificios residenciales y comerciales, desarrollada con **Kotlin** y **Jetpack Compose**.

## 📋 Descripción

Esta aplicación permite registrar, gestionar y hacer seguimiento de visitantes en diferentes edificios, proporcionando un control completo desde el ingreso hasta la salida, con capacidades de exportación y compartir datos con otras aplicaciones.

## ✨ Características Principales

### 🏗️ Gestión de Edificios
- ✅ Registro de edificios con nombre y dirección
- ✅ Vista detallada por edificio
- ✅ Navegación fluida entre pantallas

### 👥 Gestión de Visitantes
- ✅ **Registro completo**: RUT, nombre, apellido, departamento/casa destino
- ✅ **Fecha y hora automática** de ingreso
- ✅ **Preselección automática** del edificio desde vista detallada
- ✅ **Mensajes de confirmación** al registrar exitosamente

### ⏰ Control de Salidas
- ✅ **Marcar salida automática** con hora actual
- ✅ **Edición manual** de fecha y hora de salida
- ✅ **Validación de formatos** (YYYY-MM-DD HH:MM)
- ✅ **Estados visuales** (En visita / Salió)

### 📊 Listados y Filtros
- ✅ **Listado general** de todos los visitantes
- ✅ **Filtrado por edificio** en vista detallada
- ✅ **Información completa** mostrada en cards

### 📤 Exportación y Compartir
- ✅ **Formato CSV** para hojas de cálculo
- ✅ **Reporte de texto** legible y estructurado
- ✅ **Filtros avanzados**: todos, solo activos, por edificio
- ✅ **Compartir con cualquier app** (WhatsApp, Email, Drive, etc.)

## 🛠️ Tecnologías Utilizadas

- **Lenguaje**: Kotlin 2.2.0
- **UI Framework**: Jetpack Compose (BOM 2025.07.00)
- **Arquitectura**: MVVM (Model-View-ViewModel)
- **Base de Datos**: SQLite con DatabaseHelper personalizado
- **Gestión de Estado**: StateFlow y Compose State
- **Navegación**: Sistema manual con sealed classes
- **Dependencias**:
  - `androidx.lifecycle:lifecycle-viewmodel-compose`
  - `androidx.compose.material3:material3`
  - `androidx.activity:activity-compose`

## 🏗️ Arquitectura del Proyecto

```
app/src/main/java/com/ideasprojects/cesar_londono_20250803/
├── data/
│   ├── local/
│   │   ├── DatabaseHelper.kt          # Gestión de base de datos SQLite
│   │   ├── BuildingDao.kt             # DAO para edificios
│   │   └── VisitorDao.kt              # DAO para visitantes
│   └── model/
│       ├── Building.kt                # Modelo de edificio
│       └── Visitor.kt                 # Modelo de visitante
├── ui/
│   ├── theme/
│   │   └── screens/
│   │       ├── Navigation.kt          # Sistema de navegación
│   │       ├── home/Home.kt           # Pantalla principal
│   │       ├── buildings/
│   │       │   ├── Buildings.kt       # Lista de edificios
│   │       │   ├── BuildingDetailScreen.kt  # Detalle de edificio
│   │       │   └── components/        # Componentes reutilizables
│   │       └── visitors/
│   │           ├── VisitorsScreen.kt  # Lista de visitantes
│   │           └── components/        # Componentes de visitantes
│   └── viewmodel/
│       ├── BuildingViewModel.kt       # ViewModel para edificios
│       └── VisitorViewModel.kt        # ViewModel para visitantes
├── utils/
│   └── VisitorExportUtils.kt          # Utilidades de exportación
└── MainActivity.kt                    # Actividad principal
```

## 📱 Capturas de Pantalla

### Pantalla Principal
- Acceso rápido a edificios y visitantes
- Diseño moderno con Material Design 3

### Gestión de Edificios
- Lista de edificios registrados
- Formulario de registro con validación
- Vista detallada con visitantes filtrados

### Gestión de Visitantes
- Registro completo con departamento
- Botones contextuales según estado
- Edición manual de fechas/horas

### Exportación de Datos
- Múltiples formatos (CSV, Texto)
- Filtros personalizables
- Compartir con Intent de Android

## 🚀 Instalación y Configuración

### Prerrequisitos
- Android Studio Arctic Fox o superior
- JDK 11 o superior
- Android SDK API 24+ (Android 7.0)

### Pasos de Instalación

1. **Clonar el repositorio**
   ```bash
   git clone [URL_DEL_REPOSITORIO]
   cd cesar_londono_20250803
   ```

2. **Abrir en Android Studio**
   - File → Open → Seleccionar carpeta del proyecto

3. **Sincronizar dependencias**
   - El proyecto se sincronizará automáticamente
   - Si no, ejecutar: `./gradlew sync`

4. **Compilar y ejecutar**
   - Conectar dispositivo Android o iniciar emulador
   - Run → Run 'app' o `Ctrl+R`

## 📖 Guía de Uso

### 1. Registro de Edificios
1. Desde la pantalla principal, tocar "Edificios"
2. Usar el botón flotante "+" para añadir edificio
3. Completar nombre y dirección
4. Confirmar registro

### 2. Registro de Visitantes
1. **Opción A**: Desde "Visitantes" en pantalla principal
2. **Opción B**: Desde detalle de edificio (preselecciona edificio)
3. Completar formulario:
   - RUT del visitante
   - Nombre y apellido
   - Departamento/casa destino
   - Edificio (automático si viene desde detalle)
4. Confirmar registro - verás mensaje de confirmación

### 3. Gestión de Salidas
1. **Marcar salida automática**: Botón "Marcar Salida" (hora actual)
2. **Editar salida manual**: Botón "Editar Salida" (fecha/hora específica)
3. Validar formato: YYYY-MM-DD HH:MM

### 4. Exportar y Compartir
1. **Desde lista de visitantes**: Botón compartir → Menú opciones
2. **Desde detalle de edificio**: Botón compartir → Reporte específico
3. Elegir formato (CSV/Texto) y aplicación destino

## 🗄️ Base de Datos

### Estructura de Tablas

#### Tabla `buildings`
| Campo | Tipo | Descripción |
|-------|------|-------------|
| id | INTEGER PRIMARY KEY | ID único autoincrementable |
| name | TEXT | Nombre del edificio |
| address | TEXT | Dirección del edificio |

#### Tabla `visitors`
| Campo | Tipo | Descripción |
|-------|------|-------------|
| id | INTEGER PRIMARY KEY | ID único autoincrementable |
| rut | TEXT | RUT del visitante |
| name | TEXT | Nombre del visitante |
| last_name | TEXT | Apellido del visitante |
| building_id | INTEGER | ID del edificio (FK) |
| department | TEXT | Departamento/casa destino |
| entry_date | TEXT | Fecha y hora de entrada |
| exit_date | TEXT | Fecha y hora de salida (nullable) |

### Migración de Base de Datos
- **Versión 1**: Estructura inicial sin campo `department`
- **Versión 2**: Añadido campo `department` con migración segura
- **Preservación de datos**: Migración automática sin pérdida de información

## 🔧 Funcionalidades Técnicas

### Gestión de Estado
- **StateFlow** para datos reactivos
- **Compose State** para UI local
- **ViewModels** con scope de lifecycle

### Navegación
- Sistema manual con sealed classes
- Stack de navegación controlado
- Paso de parámetros entre pantallas

### Validaciones
- Formatos de fecha y hora
- Campos obligatorios en formularios
- Validación de entrada de datos

### Exportación
- Generación dinámica de CSV
- Reportes de texto estructurados
- Filtros y agrupaciones
- Intent de Android para compartir

## 🧪 Testing

### Compilación
```bash
./gradlew assembleDebug
```

### Testing Manual
1. Crear edificios de prueba
2. Registrar visitantes con diferentes estados
3. Probar edición de salidas
4. Verificar exportación en múltiples formatos
5. Validar compartir con diferentes apps

## 📝 Requerimientos Cumplidos

- ✅ **Registro persistente** de datos completos
- ✅ **Mensaje de confirmación** al registrar
- ✅ **Modificación de fecha/hora** de salida
- ✅ **Listado de visitas** con filtros
- ✅ **Compartir datos** con otras aplicaciones

## 🤝 Contribuciones

Este proyecto fue desarrollado como parte del curso de Programación Móvil en IACC.

### Estructura de Commits
- `feat:` Nuevas funcionalidades
- `fix:` Corrección de errores
- `refactor:` Refactorización de código
- `chore:` Tareas de mantenimiento

## 📄 Licencia

Este proyecto es de uso académico para el curso de Programación Móvil.

## 👨‍💻 Autor

**César Londoño**  
Estudiante de Ingeniería en Informática  
Instituto IACC

---

## 📞 Soporte

Para reportar problemas o sugerir mejoras, crear un issue en el repositorio del proyecto.

---

*Desarrollado con ❤️ usando Kotlin y Jetpack Compose*
