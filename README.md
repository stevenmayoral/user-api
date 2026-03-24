# User API - Spring Boot

## 📌 Descripción
API REST desarrollada con Spring Boot para la gestión de usuarios en memoria.

La aplicación permite realizar operaciones CRUD, filtrado dinámico y autenticación básica, cumpliendo con validaciones específicas como formato de RFC, validación de teléfono y cifrado de contraseñas.

---

## 🚀 Tecnologías utilizadas

- Java 17
- Spring Boot 3
- Maven
- Postman (para pruebas)

---

## ⚙️ Cómo ejecutar el proyecto

1. Clonar el repositorio:
```bash
https://github.com/stevenmayoral/user-api.git
---
Entrar al proyecto:
cd user-api
---
Compilar:
mvn clean install
---
Ejecutar:
mvn spring-boot:run
---
La API estará disponible en:
   http://localhost:8080
---   
📦 Estructura del proyecto
src/main/java/com/test
 ├── controller
 ├── service
 ├── model
 ├── util
🔗 Endpoints
---
🔹 Obtener usuarios
GET /users
🔹 Obtener usuarios con filtro

Formato:
  /users?filter=campo+operador+valor

Ejemplos:
  /users?filter=name%2Bco%2Buser
  /users?filter=email%2Bew%2Bmail.com
  /users?filter=phone%2Bsw%2B555
  /users?filter=taxId%2Beq%2BAARR990101XXX
---
Operadores:
  co → contiene
  eq → igual
  sw → inicia con
  ew → termina con
🔹 Crear usuario
POST /users
  {
    "email": "test@mail.com",
    "name": "test",
    "phone": "5555555555",
    "password": "123456",
    "taxId": "TEST990101XXX"
  }
🔹 Actualizar usuario
  PATCH /users/{id}
🔹 Eliminar usuario
  DELETE /users/{id}
🔹 Login
  POST /login
  {
    "taxId": "TEST990101XXX",
    "password": "123456"
  }
---
✅ Validaciones implementadas
  Formato de RFC válido (taxId)
  Número telefónico válido (10 dígitos, con o sin prefijo)
  taxId único
  Password encriptado usando AES
  Password no visible en respuestas (WRITE_ONLY)
  Fecha automática en zona horaria de Madagascar
---
🔐 Seguridad
  Encriptación de contraseñas mediante algoritmo AES
  Exclusión del password en respuestas JSON
---  
📂 Postman Collection
  Se incluye una colección de Postman para facilitar las pruebas de los endpoints:
  UserAPI.postman_collection.json

---
🧪 Notas
Los datos se almacenan en memoria (no persistentes)
No se utiliza base de datos
El cifrado AES se implementa con fines demostrativos
---
📈 Mejoras futuras
  Integración con base de datos (MySQL / PostgreSQL)
  Autenticación con JWT
  Manejo global de excepciones
  Documentación con Swagger/OpenAPI
  Pruebas unitarias (JUnit)
---  
👤 Autor
Steven Mayoral Comesaña 
