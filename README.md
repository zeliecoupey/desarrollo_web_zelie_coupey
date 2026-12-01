# Tarea 5 - Desarrollo Web CC5002

## Descripción

Aplicación desarrollada con Spring Boot que incluye la administración de los registros asociados a los avistamientos de aves, el acceso autenticado al historial de mensajes y un gráfico público con estadísticas de registros vigentes y eliminados.

## Tecnologías utilizadas

- Java 17
- Spring Boot
- Spring Security
- Spring Data JPA
- MySQL
- Thymeleaf
- HTML, CSS y JavaScript
- Fetch API

## Funcionalidades

### Administración de registros

La URL `/admin-registros` presenta una galería de fotografías y videos ordenada desde el registro más reciente al más antiguo.

Cada registro muestra:

- Nombre del archivo
- Fecha y hora del avistamiento
- Nombre de la comuna
- Correo electrónico del voluntario
- Botón para eliminar el registro

Al eliminar un registro, el usuario debe ingresar un motivo obligatorio de entre 5 y 200 caracteres. La aplicación marca el registro con `eliminado = 1` en la base de datos y crea una entrada en la tabla `log`.

Esta sección está protegida por Spring Security y solo admite:

- Usuario: `cc5002`
- Contraseña: `examen2026-2`

### Mensajes del sistema

La URL `/mensajes-log` muestra los registros de la tabla `log` desde el mensaje más reciente al más antiguo.

Esta sección admite a:

- Usuario `cc5002` con contraseña `examen2026-2`
- Usuario `auditor` con contraseña `log-auditor`

### Estadísticas

La URL pública `/estadisticas-registros` muestra un gráfico con:

- Cantidad de registros vigentes
- Cantidad de registros eliminados

## Requisitos

- Java 17 o superior
- Maven, o el Maven Wrapper incluido en el proyecto
- MySQL
- Base de datos `tarea2`
- Las tablas de las tareas anteriores
- Las modificaciones de base de datos entregadas con la Tarea 5

## Configuración de MySQL

Importar la base de datos y ejecutar primero el archivo SQL adjunto a la Tarea 5:

```sql
alter table registro add column eliminado TINYINT(1) not null default 0;

CREATE TABLE log (
    id                  int auto_increment,
    fecha               datetime not null DEFAULT CURRENT_TIMESTAMP,
    mensaje             varchar(300) not null,
    primary key(id)
)
ENGINE = INNODB
DEFAULT CHARACTER SET = utf8
COLLATE = utf8_bin;
```

El proyecto utiliza las siguientes variables de entorno:

- `DB_PASSWORD`: contraseña del usuario MySQL
- `UPLOADS_DIR`: ruta absoluta o relativa de la carpeta `uploads`

La configuración predeterminada usa el usuario `cc5002` y busca los archivos en `../../uploads`. Para usar el proyecto en Windows, por ejemplo, puede configurarse:

```powershell
$env:DB_PASSWORD="programacionweb"
$env:UPLOADS_DIR="C:\Users\coupe\desarrollo_web_zelie_coupey\uploads"
```

Estas credenciales deben reemplazarse si el usuario o la contraseña de MySQL son diferentes en el equipo donde se ejecuta el proyecto.

## Ejecución

Desde el directorio que contiene el archivo `pom.xml`:

```powershell
./mvnw.cmd spring-boot:run
```

En sistemas compatibles con Linux o macOS:

```bash
./mvnw spring-boot:run
```

Una vez iniciada la aplicación, puede abrirse:

- Administración de registros: http://localhost:8080/admin-registros
- Mensajes del sistema: http://localhost:8080/mensajes-log
- Estadísticas públicas: http://localhost:8080/estadisticas-registros

## Decisiones implementadas

- Las eliminaciones no borran físicamente los archivos. Solo se actualiza el valor de la columna `eliminado` en la tabla `registro`, de modo que los archivos puedan conservarse y los cambios puedan ser auditados.
- El motivo de eliminación se valida tanto en el navegador como en el servidor. Debe tener entre 5 y 200 caracteres.
- Los registros y los mensajes se obtienen ordenados desde el más reciente al más antiguo.
- Spring Security protege las rutas privadas según los dos roles de usuario definidos por la tarea.
- La página de estadísticas consulta los totales vigentes y eliminados mediante un endpoint público.
- Los archivos se sirven desde el directorio configurado mediante `UPLOADS_DIR`, permitiendo reutilizar la carpeta `uploads` utilizada en la Tarea 3.


