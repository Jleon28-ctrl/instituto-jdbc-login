# Sistema Académico Instituto - JDBC Login

**Institución:** ESFOT - Escuela de Formación de Tecnólogos

**Materia:** Programación Orientada a Objetos

**Estudiante:** Jhon León

**Tema:** Taller guiado: sistema académico con login (Java + JDBC + MySQL)

## 📝 Descripción del Proyecto
Aplicación de consola desarrollada en Java que permite la gestión de un sistema académico. Implementa autenticación por usuario y contraseña, autorización por perfiles (Estudiante y Profesor) y el registro/consulta de calificaciones en una base de datos MySQL.

*   **Estudiantes:** Pueden iniciar sesión y consultar exclusivamente sus propias notas.
*   **Profesores:** Pueden iniciar sesión, consultar la lista de estudiantes/asignaturas, registrar notas y consultar todas las notas del sistema.

## 🛠️ Requisitos e Instalación del Driver
Para ejecutar este proyecto localmente, necesitas:
1.  **Java JDK** (versión 8 o superior).
2.  **MySQL** (versión 8.0.16 o superior, necesario para las restricciones `CHECK`).
3.  **Driver MySQL Connector/J**: 
    *   Descárgalo desde [dev.mysql.com/downloads/connector/j/](https://dev.mysql.com/downloads/connector/j/).
        <img width="1920" height="1170" alt="image" src="https://github.com/user-attachments/assets/d2ecb6a4-5b70-40af-aaa5-3e757fe8c6f3" />
    *   En IntelliJ IDEA, ve a `File > Project Structure > Libraries > + > Java` y selecciona el archivo `.jar` descargado.

## ⚙️ Configuración de Variables de Entorno
Por motivos de seguridad, **no se han subido credenciales reales al repositorio**. La clase `conectorMySQL` lee las credenciales desde variables de entorno.
En IntelliJ IDEA:
1. Ve a `Run > Edit Configurations`.
2. En la configuración de tu clase `Main`, busca el campo **Environment variables**.
3. Añade las siguientes dos variables:
   *   `MYSQL_USER` = tu_usuario_local (ej. `root`)
   *   `MYSQL_PASSWORD` = tu_contraseña_local

## 🗄️ Base de Datos
1.  Abre tu gestor de base de datos (phpMyAdmin, MySQL Workbench, etc.).
2.  Ejecuta el script ubicado en la carpeta `sql/instituto.sql`. Este script creará las 4 tablas necesarias (`estudiantes`, `asignaturas`, `usuarios`, `notas`) en orden de dependencia e insertará datos ficticios de prueba.
3.  Asegúrate de que el nombre de la base de datos sea `instituto`.

## 🚀 Ejecución
1.  Abre el proyecto en IntelliJ IDEA.
2.  Configura tus variables de entorno (ver sección anterior).
3.  Ejecuta la clase `Main.java`.
4.  Interactúa con el menú en la consola.

## 🔑 Cuentas de Prueba
El script SQL incluye las siguientes cuentas ficticias (las contraseñas están encriptadas con SHA2 en la base de datos):

*   **Profesor:** 
    *   Usuario: `profesor` | Contraseña: `profe123`
*   **Estudiante (Ana):** 
    *   Usuario: `ana` | Contraseña: `ana123`
*   **Estudiante (Luis):** 
    *   Usuario: `luis` | Contraseña: `luis123`

## ✅ Resultados de las Pruebas Realizadas
- [x] Conexión exitosa a la base de datos MySQL mediante JDBC.
- [x] Login correcto para ambos perfiles (Estudiante y Profesor).
- [x] Credenciales incorrectas rechazadas correctamente.
- [x] El profesor puede registrar notas válidas (0 a 10) y consultar todas las notas.
- [x] El estudiante solo puede visualizar sus propias notas (no las de otros).
- [x] Notas fuera de rango (-1, 11) rechazadas por el sistema.
- [x] Notas duplicadas (mismo estudiante y asignatura) rechazadas por restricción de MySQL.
- [x] Cierre de sesión funcional, permitiendo el ingreso de otro perfil.
