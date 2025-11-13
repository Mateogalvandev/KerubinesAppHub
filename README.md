# Kerubines App

Kerubines App es un sistema de gestión desarrollado para facilitar el manejo de usuarios y productos, con funcionalidades orientadas a la administración y control interno. Este proyecto está construido principalmente usando **Java**, **Spring Boot** y **HTML** para las vistas, empleando patrones modernos de desarrollo y seguridad.

## Características principales

- **Gestión de Usuarios:** Registro, edición, eliminación y autenticación segura de usuarios, con roles y permisos.
- **Gestión de Productos:** Alta, modificación, consulta y baja de productos, incluyendo control de stock y atributos relevantes (nombre, talla, color, descripción).
- **Gestión de Ventas:** Registro y seguimiento de ventas, con asociación de productos y usuarios.
- **Interfaz web:** Vistas responsivas para login, registro, edición de usuario y gestión de productos.

## Estructura del proyecto

- `/src/main/java/com/kerubinesapp/mateogdev/service`: Lógica de negocio de usuarios, productos y ventas.
- `/src/main/java/com/kerubinesapp/mateogdev/repository`: Repositorios JPA para acceso a datos.
- `/src/main/resources/templates`: Vistas HTML para la interacción del usuario.
- `/src/main/resources/static/css`: Hojas de estilos CSS para la interfaz.

## Tecnologías utilizadas

- **Java 17+**
- **Spring Boot** (Spring Security, Spring Data JPA)
- **Thymeleaf** para plantillas HTML
- **H2/MySQL** como base de datos (configurable)
- **Bootstrap/CSS personalizado** para la interfaz

## Instalación y ejecución

1. Clona el repositorio:
   ```bash
   git clone https://github.com/Mateogalvandev/kerubinesApp.git
   ```
2. Configura tu base de datos en `application.properties`.
3. Ejecuta el proyecto con Maven o desde tu IDE:
   ```bash
   mvn spring-boot:run
   ```
4. Accede a la app en [http://localhost:8080](http://localhost:8080).

## Contribución

¡Las contribuciones son bienvenidas! Haz un fork del repositorio y envía tu pull request.
---

**Desarrollado por [Mateogalvandev](https://github.com/Mateogalvandev)**
