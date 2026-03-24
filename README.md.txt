# User API - Spring Boot

## Descripción
API REST desarrollada con Spring Boot para la gestión de usuarios en memoria.

Permite:
- Crear usuarios
- Consultar usuarios
- Filtrar usuarios dinámicamente
- Autenticación básica (login)

---

## Tecnologías
- Java 17
- Spring Boot 3
- Maven

---

## Cómo ejecutar

1. Clonar o descargar el proyecto
2. Abrir en Eclipse
3. Ejecutar la clase:
   UserApiApplication

4. La API estará disponible en:
   http://localhost:8080

---

## Endpoints

### 🔹 Obtener usuarios
GET /users

---

### 🔹 Obtener usuarios con filtro

Formato:

/users?filter=campo+operador+valor

Ejemplos:

- /users?filter=name%2Bco%2Buser
- /users?filter=email%2Bew%2Bmail.com
- /users?filter=phone%2Bsw%2B555
- /users?filter=taxId%2Beq%2BAARR990101XXX

Operadores:
- co → contiene
- eq → igual
- sw → inicia con
- ew → termina con

---

### 🔹 Crear usuario
POST /users

```json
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
Validaciones implementadas
-RFC válido (formato mexicano)
-Teléfono válido
-taxId único
-Password encriptado (AES)
-Password no expuesto en respuestas
-Fecha automática en zona Madagascar