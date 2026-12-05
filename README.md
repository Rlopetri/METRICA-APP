
# MÉTRICA APP
## Sistema de Gestión y Control de Inventario

**Empresa:** MÉTRICA Soluciones Constructivas  
**Desarrollador:** Roberto de Jesús López Trinidad  
**Institución:** Universidad Tecmilenio  
**Estado del proyecto:** En desarrollo  
**Versión:** Beta en desarrollo

---

## Tabla de contenidos

1. [Resumen ejecutivo](#1-resumen-ejecutivo)
2. [Arquitectura del sistema](#2-arquitectura-del-sistema)
3. [Requerimientos técnicos](#3-requerimientos-técnicos)
4. [Instalación](#4-instalación)
5. [Configuración](#5-configuración)
6. [Uso del sistema](#6-uso-del-sistema)
7. [Pruebas unitarias](#7-pruebas-unitarias)
8. [Integración continua](#8-integración-continua)
9. [Despliegue local](#9-despliegue-local)
10. [Control de versiones](#10-control-de-versiones)
11. [Estado del desarrollo](#11-estado-del-desarrollo)
12. [Autor](#12-autor)

---

## 1. Resumen ejecutivo

### Descripción del proyecto

MÉTRICA APP es un sistema web desarrollado para mejorar la gestión y el control de inventarios de MÉTRICA Soluciones Constructivas, centralizando la información de materiales, herramientas, equipos, mobiliario y otros recursos utilizados en sus operaciones.

### Problemática

El control de inventarios mediante registros manuales dificulta la actualización de existencias, la identificación de los recursos disponibles y el seguimiento de los materiales y herramientas utilizados en los proyectos.

Esta situación genera riesgos de pérdidas, diferencias de inventario, duplicidad de registros y falta de trazabilidad.

### Solución propuesta

Desarrollar un sistema web que permita digitalizar los registros del almacén, facilitar la consulta de información, controlar los movimientos de inventario y fortalecer la seguridad mediante mecanismos de autenticación de usuarios.

El desarrollo se realiza de manera incremental, utilizando herramientas de gestión ágil, control de versiones, pruebas unitarias e integración continua.

---

## 2. Arquitectura del sistema

El sistema utiliza una arquitectura por capas basada en el patrón Modelo-Vista-Controlador (MVC).

| Capa | Tecnología | Función |
|---|---|---|
| Presentación | HTML, CSS y Thymeleaf | Interfaces de usuario |
| Controladores | Spring MVC | Gestión de solicitudes web |
| Servicios | Java y Spring Boot | Lógica de negocio |
| Persistencia | Spring Data JPA e Hibernate | Acceso a datos |
| Base de datos | MySQL | Almacenamiento de información |
| Seguridad | Spring Security y BCrypt | Autenticación y protección de contraseñas |

### Flujo de comunicación

```text
Usuario
   |
Navegador web
   |
Spring Security
   |
Controladores MVC
   |
Servicios
   |
Repositorios JPA
   |
MySQL
```

### Estructura del proyecto

```text
METRICA-APP/
├── .github/
│   └── workflows/
├── metrica-inventario/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/
│   │   │   │   └── com.metrica.inventario/
│   │   │   └── resources/
│   │   │       ├── templates/
│   │   │       └── application.properties
│   │   └── test/
│   └── pom.xml
├── .gitignore
└── README.md
```

---

## 3. Requerimientos técnicos

### Ambiente de desarrollo

| Componente | Especificación |
|---|---|
| Lenguaje | Java 11 |
| Framework | Spring Boot 2.7.18 |
| Base de datos | MySQL 8.0 |
| Servidor web | Apache Tomcat integrado |
| Gestor de dependencias | Apache Maven |
| Entorno de desarrollo | IntelliJ IDEA |
| Gestión de base de datos | MySQL Workbench |
| Control de versiones | Git y GitHub |
| Pruebas unitarias | JUnit 5 |
| Integración continua | GitHub Actions |
| Gestión del proyecto | GitHub Projects y Zube |
| Puerto de aplicación | 8080 |

### Dependencias principales

- Spring Boot Starter Web.
- Spring Boot Starter Thymeleaf.
- Spring Boot Starter Data JPA.
- Spring Boot Starter Security.
- MySQL Connector.
- Spring Boot Starter Test.

Las dependencias se administran mediante el archivo `pom.xml`.

---

## 4. Instalación

### 4.1 Clonar el repositorio

```bash
git clone https://github.com/Rlopetri/METRICA-APP.git
cd METRICA-APP
git checkout develop
```

### 4.2 Abrir el proyecto

1. Iniciar IntelliJ IDEA.
2. Abrir el proyecto descargado.
3. Identificar el módulo `metrica-inventario`.
4. Configurar Java 11 como SDK.
5. Cargar las dependencias de Maven mediante el archivo `pom.xml`.

### 4.3 Crear la base de datos

Ejecutar las siguientes instrucciones en MySQL Workbench:

```sql
CREATE DATABASE IF NOT EXISTS metrica_inventario
CHARACTER SET utf8mb4
COLLATE utf8mb4_unicode_ci;

USE metrica_inventario;
```

La aplicación utiliza JPA e Hibernate para gestionar las entidades y, con la configuración de desarrollo correspondiente, generar las tablas necesarias.

---

## 5. Configuración

La configuración de la aplicación se encuentra en:

```text
metrica-inventario/src/main/resources/application.properties
```

### Variables de entorno

Configurar las siguientes variables en IntelliJ IDEA, dentro de Run/Debug Configurations:

| Variable | Descripción |
|---|---|
| DB_USER | Usuario de conexión a MySQL |
| DB_PASSWORD | Contraseña de conexión a MySQL |
| METRICA_ADMIN_PASSWORD | Contraseña inicial del administrador |

Las credenciales reales no deben almacenarse directamente en el código fuente ni publicarse en GitHub.

### Usuario administrador

La clase `DatosIniciales.java` permite crear el usuario administrador cuando este no existe en la base de datos.

- Usuario inicial: `admin`.
- Rol: `ADMIN`.
- Contraseña: definida mediante la variable de entorno.
- Protección de contraseña: BCrypt.

La contraseña inicial se utiliza durante la creación del usuario. Modificar la variable de entorno no cambia automáticamente la contraseña de un usuario existente.

---

## 6. Uso del sistema

### 6.1 Inicio de sesión

Acceder a:

```text
http://localhost:8080/login
```

Introducir las credenciales del usuario autorizado.

El sistema valida las credenciales y permite el acceso al menú principal cuando son correctas. En caso contrario, presenta un mensaje de error.

### 6.2 Menú principal

El menú principal permite visualizar los módulos del sistema y acceder a las funcionalidades disponibles.

### 6.3 Registro de productos

Ingresar al módulo de productos y capturar los datos solicitados en el formulario.

El sistema incorpora validaciones para evitar registros con códigos duplicados, categorías no permitidas y cantidades negativas.

### 6.4 Clasificación de productos

Los productos se organizan mediante las siguientes categorías:

- Materiales.
- Herramientas.
- Equipos.
- Mobiliario.
- Otros.

### 6.5 Actualización de productos

Permite modificar la información de los productos registrados, protegiendo las existencias contra modificaciones directas desde la función de edición.

### 6.6 Consulta de inventario

Permite visualizar los productos registrados y realizar búsquedas y filtrados para facilitar la localización de los recursos disponibles.

### 6.7 Cierre de sesión

Seleccionar el botón Cerrar sesión para finalizar el acceso al sistema.

---

## 7. Pruebas unitarias

Las pruebas unitarias se desarrollaron utilizando JUnit 5.

### Clases de prueba

| Clase | Pruebas ejecutadas | Aprobadas |
|---|---:|---:|
| ProductoTest.java | 6 | 6 |
| UsuarioTest.java | 6 | 6 |
| Total | 12 | 12 |

### Resultados

| Indicador | Resultado |
|---|---|
| Pruebas ejecutadas | 12 |
| Pruebas satisfactorias | 12 |
| Fallos | 0 |
| Errores | 0 |
| Pruebas omitidas | 0 |
| Porcentaje de aprobación | 100 % |
| Resultado de Maven | BUILD SUCCESS |

### Ejecución de pruebas

Desde IntelliJ IDEA:

1. Abrir el panel Maven.
2. Seleccionar Lifecycle.
3. Ejecutar la opción `test`.
4. Verificar los resultados en la consola.

También pueden ejecutarse desde una terminal con Maven instalado:

```bash
cd metrica-inventario
mvn test
```

Los resultados corresponden al alcance de las pruebas implementadas al 4 de diciembre de 2026.

---

## 8. Integración continua

El proyecto utiliza GitHub Actions para automatizar la compilación y ejecución de pruebas unitarias.

El flujo de integración continua permite:

- Validar los cambios incorporados al repositorio.
- Ejecutar automáticamente las pruebas unitarias.
- Identificar errores de compilación.
- Verificar las integraciones realizadas mediante Pull Requests.
- Mantener evidencia del historial de ejecuciones.

### Resultados registrados

| Indicador | Resultado |
|---|---:|
| Ejecuciones automatizadas | 11 |
| Ejecuciones satisfactorias | 11 |
| Ejecuciones fallidas | 0 |
| Porcentaje de éxito | 100 % |

Resultados registrados al 4 de diciembre de 2026.

---

## 9. Despliegue local

### Ejecución mediante IntelliJ IDEA

1. Verificar que el servicio de MySQL se encuentre activo.
2. Confirmar la configuración de las variables de entorno.
3. Abrir la clase `MetricaApplication.java`.
4. Ejecutar la configuración METRICA APP.
5. Verificar el arranque del servidor Tomcat en el puerto 8080.
6. Abrir el navegador web.

```text
http://localhost:8080
```

El ambiente local permite realizar pruebas funcionales y validar los incrementos desarrollados antes de su liberación definitiva.

### Empaquetado mediante Maven

Con Maven instalado, ejecutar desde el módulo `metrica-inventario`:

```bash
mvn clean package
```

El archivo JAR generado se ubicará en el directorio `target`.

Para ejecutarlo, configurar previamente las variables de entorno y utilizar:

```bash
java -jar target/NOMBRE-DEL-ARCHIVO.jar
```

Sustituir `NOMBRE-DEL-ARCHIVO.jar` por el nombre real del archivo generado.

---

## 10. Control de versiones

El desarrollo utiliza Git y GitHub para administrar los cambios del código fuente.

### Estrategia de ramas

| Rama | Propósito |
|---|---|
| main | Versiones estables y liberaciones |
| develop | Integración de funcionalidades |
| feature/* | Desarrollo de requerimientos específicos |

### Flujo de trabajo

1. Seleccionar un requerimiento.
2. Crear una rama de desarrollo.
3. Implementar la funcionalidad.
4. Ejecutar las pruebas correspondientes.
5. Registrar los cambios mediante commits.
6. Publicar la rama en GitHub.
7. Crear un Pull Request.
8. Validar mediante GitHub Actions.
9. Integrar los cambios a develop.
10. Actualizar el estado del requerimiento.

El seguimiento de actividades se realiza mediante GitHub Projects y Zube.

---

## 11. Estado del desarrollo

### Funcionalidades implementadas

| ID | Requerimiento | Estado técnico |
|---|---|---|
| RF-01 | Inicio de sesión de usuarios | Implementado |
| RF-04 | Registro de productos | Implementado |
| RF-05 | Clasificación de productos | Implementado |
| RF-06 | Actualización de productos | Implementado |
| RF-09 | Consulta de inventario | Implementado |

### Funcionalidades pendientes de desarrollo

| ID | Requerimiento |
|---|---|
| RF-02 | Administración de usuarios |
| RF-03 | Asignación de roles y permisos |
| RF-07 | Registro de entradas de productos |
| RF-08 | Registro de salidas de productos |
| RF-10 | Historial de movimientos |
| RF-11 | Reportes de inventario |
| RF-12 | Alertas de inventario |
| GA-01 | Documentación, implementación y liberación final |

El sistema se encuentra en desarrollo incremental. Las funcionalidades pendientes serán incorporadas conforme a la planificación del proyecto.

---

## 12. Autor

**Roberto de Jesús López Trinidad**

Ingeniería Industrial y de Sistemas.

Universidad Tecmilenio.

Proyecto desarrollado para MÉTRICA Soluciones Constructivas.

---

© 2026 MÉTRICA APP — Sistema de Gestión y Control de Inventario.
