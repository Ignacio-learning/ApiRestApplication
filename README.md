# 🚀 Foro Hub - API REST

## 📖 Descripción
Foro Hub es una API RESTful construida con **Java y Spring Boot** que simula el backend de un foro de discusiones. Permite a los usuarios registrar, listar, actualizar y eliminar tópicos de conversación. El proyecto implementa medidas de seguridad robustas, restringiendo el acceso a las rutas únicamente a usuarios autenticados mediante **JSON Web Tokens (JWT)**.

Este proyecto es parte del Challenge Back End de **Alura Latam**.

## 🛠️ Tecnologías Utilizadas
* **Java**
* **Spring Boot 3** (Web, Data JPA, Security, Validation)
* **Spring Security & JWT (Auth0)** para autenticación y autorización.
* **MySQL** como base de datos relacional.
* **Flyway** para el manejo y control de migraciones de la base de datos.
* **Hibernate / JPA** para el mapeo objeto-relacional (ORM).
* **Lombok** para reducir el código boilerplate (getters, setters, constructores).
* **Insomnia / Postman** para pruebas de la API.

## ✨ Funcionalidades
1. **Autenticación de Usuarios:** Sistema de login que valida credenciales en la base de datos y devuelve un token JWT con expiración de 2 horas.
2. **Control de Acceso:** Filtro de seguridad (`OncePerRequestFilter`) que protege las rutas del foro.
3. **CRUD de Tópicos:**
   * **Crear:** Registro de nuevos tópicos con validación de campos y prevención de duplicados.
   * **Listar:** Obtención de todos los tópicos ordenados por fecha de creación, con soporte de paginación.
   * **Detallar:** Búsqueda de un tópico específico por su ID.
   * **Actualizar:** Modificación del título o mensaje de un tópico existente.
   * **Eliminar:** Borrado lógico/físico de un tópico de la base de datos.

## ⚙️ Instalación y Configuración

1. **Clonar el repositorio:**
   ```bash
   git clone [https://github.com/tu-usuario/foro-hub.git](https://github.com/tu-usuario/foro-hub.git)
   ```

2. **Configurar la Base de Datos:**
   * Crea una base de datos en MySQL llamada `foro_hub_db`.
   * Abre el archivo `src/main/resources/application.properties` y actualiza tus credenciales:
     ```properties
     spring.datasource.username=TU_USUARIO_MYSQL
     spring.datasource.password=TU_CONTRASEÑA_MYSQL
     ```

3. **Ejecutar el proyecto:**
   * La aplicación creará automáticamente las tablas necesarias al arrancar e insertará un usuario de prueba.

## 🔐 ¿Cómo probar la API?

### 1. Iniciar Sesión (Obtener Token)
* **Endpoint:** `POST http://localhost:8080/login`
* **Body (JSON):**
  ```json
  {
      "login": "ignacio",
      "password": "123456"
  }
  ```
* Guarda el token recibido en la respuesta.

### 2. Consumir las Rutas Protegidas
Para interactuar con los tópicos, debes enviar el token en los **Headers** de tu petición HTTP:
* **Key:** `Authorization`
* **Value:** `Bearer TU_TOKEN_AQUI`

**Endpoints Disponibles:**
* `POST /topics` - Crea un tópico nuevo.
* `GET /topics` - Lista todos los tópicos.
* `GET /topics/{id}` - Muestra un tópico por ID.
* `PUT /topics/{id}` - Actualiza un tópico por ID.
* `DELETE /topics/{id}` - Elimina un tópico por ID.
