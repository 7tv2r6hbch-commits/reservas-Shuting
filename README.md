# Sistema de Reservas

## Descripcion

El sistema de gestión de citas es un proyecto práctico integral desarrollado por mí en el proyecto del primer año Proyecto Intermodular de DAM.

El sistema se conecta a la base de datos MySQL a través de la interfaz gráfica JavaFX para realizar la gestión de usuarios, recursos e información de citas. El proyecto integra conocimientos del curso como el diseño de bases de datos, el desarrollo SQL, la programación Java, el acceso a datos JDBC y el desarrollo de interfaces gráficas.

El objetivo del proyecto es construir un sistema completo de prototipo de gestión de citas para sentar las bases para el desarrollo web y la expansión de la API REST en el segundo año académico.

---
## Difcultades encontradas

* Gestión de usuarios

* Gestión de recursos

* Hacer una nueva cita

* Preguntar sobre la cita

* Modificar la información de la cita

* Eliminar el registro de la cita

* Conexión a la base de datos JDBC

* Almacenamiento persistente de datos de MySQL

* Interfaz gráfica de JavaFX

* Programación orientada a objetos (OOP)

* Control de versiones de Git y GitHub

---

### Estructura del proyecto

src/

* controller
    * Controladores JavaFX 
* dao 
  * Clases de acceso a datos（DAO）
* model
    * Entidades del sistema
        * Usuario
        * Recurso
        * Reserva
* database
    * configuracion de conexion JDBC
* view
    * interfases graficas（FXML）
* main
    * Clase principal de ejecucion

---

## Teecnologias utilizadas

* Java
* JavaFX
* JDBC
* MySQL
* Git
* GitHub
* IntelliJ IDEA / NetBeans

---

## Base de datos

#### El sistema incluye principalmente las siguientes entidades:

* Usuario
* Administrador
* UsuarioNormal
* Recurso
* Horario
* Reserva

Estas entidades están conectadas a través de claves primarias y claves extranjeras para realizar funciones de reserva de recursos y gestión de usuarios.

---

## Flujo de funcionamiento

1. El usuario inicia el sistema.
2. El programa se conecta a la base de datos a través de JDBC.
3. Los usuarios pueden administrar usuarios, recursos e información de citas.
4. El sistema realiza la operación de adición, eliminación, modificación y comprobación (CRUD).
5. Los datos se guardan en la base de datos en tiempo real.

---

## Dificultades encontradas

#### En el proceso de desarrollo del proyecto en el primer año académico, se han completado las siguientes etapas:

1. Diseño de base de datos

* Análisis del sistema de información
* Diseño de diagrama de relación de entidad ER
* Normalización del modelo

2. Realización de la base de datos

* Diseño de modelo de relación
* Script de construcción de tablas SQL
* Inserción y pruebas de datos
* Desarrollo de declaraciones de consulta

3. Prototipo de front-end web

* HTML
* CSS
* Verificación del formulario
* Diseño receptivo

4. Aplicación de escritorio JavaFX

* Diseño de interfaz gráfica
* Acceso a los datos de JDBC
* Realización de la función CRUD

5. Diseño de REST API 

* OpenAPI 3.0
* Swagger UI
* Documento de muestra JSON

Como preparación preliminar para el desarrollo de back-end del segundo año académico.

---

## Dificultades encontradas en el proceso de desarrollo

#### Durante el desarrollo del proyecto, se encuentran principalmente los siguientes problemas:

* Relación de base de datos y procesamiento de restricciones de clave principal y clave externa
* Configuración de la conexión JDBC
* #### JavaFX
* Implementación de la función CRUD

A través de la consulta de información, el código de depuración y las pruebas continuas, el desarrollo del sistema finalmente se completó.

---

## Dirección de mejora futura

* Implementar la API REST completa
* Inicio de sesión y gestión de usuarios
* Desarrollo front-end de la versión web
* Función de notificación por correo electrónico
* etc

---

## Conclucion

Este proyecto me ayuda a integrar la base de datos, la programación, el desarrollo front-end y el conocimiento de ingeniería de software en un sistema completo.

#### A través de este proyecto, he dominado:

* Modelado y diseño de bases de datos
* Desarrollo SQL
* Java
* Acceso a los datos de JDBC
* Desarrollo de interfaz gráfica JavaFX
* Git 与 GitHub 协作开发

Al mismo tiempo, también sentó las bases para la expansión del proyecto y el desarrollo a nivel empresarial del segundo año académico.

---

Autor

ShutingWu

DAM 

IES Severo Ochoa