# Fase3PI2 – API de Reservas (Guía de pruebas con Postman)

Este proyecto es una **API REST desarrollada con Spring Boot** para la gestión de **reservas deportivas**. En este documento se explica **exclusivamente cómo probar la API usando Postman**, que es la forma más sencilla y recomendada (especialmente en Windows).

---

## Requisitos previos

Antes de empezar, asegúrate de tener:

* **Java 17** (o compatible)
* **Maven**
* **MariaDB** en ejecución
* **Postman** instalado

Postman no es estrictamente necesario pero es la opción más cómoda. También es
posible realizar las consultas desde la herramienta HTTP Client que incorpora 
IntelliJ Idea o desde la terminal mediante el comando `curl`, por ejemplo.

---

## Configuración de la base de datos

La configuración se encuentra en:

```
src/main/resources/application.properties
```

Ejemplo:

```
spring.datasource.url=jdbc:mariadb://192.168.0.105:3306/fase3pi2
spring.datasource.username=root
spring.datasource.password=1234
spring.jpa.hibernate.ddl-auto=update
```

⚠️ Ajusta estos valores según tu entorno.

---

## Arrancar la aplicación

Desde IntelliJ Idea, dale al botón de 'Run' que se encuentra en la banda superior derecha 
de la ventana para ejecutar la aplicación de SpringBoot

Si el arranque es correcto, la API estará disponible en:

```
http://localhost:8080/api-rest
```

---

## Uso de Postman

### Crear una colección

1. Abre **Postman**
2. Pulsa en **Collections → New Collection**
3. Nombre recomendado: `Fase3PI2 - Reservas API`

Todos los endpoints parten de:

```
http://localhost:8080/api-rest/reservas
```

---

## Modelo de datos: Reserva

Cuerpo JSON que se usará en POST y PUT:

```json
{
  "nombre": "Juan Pérez",
  "telefono": "+34600123456",
  "deporte": "Fútbol",
  "dia": "2026-02-10",
  "hora": "18:00"
}
```

El campo `id` se genera automáticamente.

---

## Endpoints y pruebas en Postman

### 1. Obtener todas las reservas

* **Método:** GET
* **URL:**

  ```
  http://localhost:8080/api-rest/reservas
  ```
* **Body:** vacío

Respuesta esperada: lista JSON con todas las reservas.

---

### 2. Obtener una reserva por ID

* **Método:** GET

* **URL:**

  ```
  http://localhost:8080/api-rest/reservas/{id}
  ```

  Ejemplo:

  ```
  http://localhost:8080/api-rest/reservas/1
  ```

* **Resultado:**

    * `200 OK` si existe
    * `404 Not Found` si no existe

---

### 3. Crear una nueva reserva

* **Método:** POST
* **URL:**

  ```
  http://localhost:8080/api-rest/reservas
  ```
* **Headers:**

    * `Content-Type: application/json`
* **Body → raw → JSON:**

```json
{
  "nombre": "Ana López",
  "telefono": "+34611222333",
  "deporte": "Padel",
  "dia": "2026-02-12",
  "hora": "20:00"
}
```

Respuesta: reserva creada con su `id`.

---

### 4. Actualizar una reserva

* **Método:** PUT
* **URL:**

  ```
  http://localhost:8080/api-rest/reservas/{id}
  ```
* **Headers:**

    * `Content-Type: application/json`
* **Body → raw → JSON:**

```json
{
  "nombre": "Juan Actualizado",
  "telefono": "+34600999888",
  "deporte": "Tenis",
  "dia": "2026-02-15",
  "hora": "19:00"
}
```

* **Resultado:**

    * `200 OK` → Reserva actualizada correctamente
    * `404 Not Found` si el ID no existe

---

### 5. Eliminar una reserva

* **Método:** DELETE

* **URL:**

  ```
  http://localhost:8080/api-rest/reservas/{id}
  ```

* **Resultado:**

    * `200 OK` → Reserva borrada correctamente
    * `404 Not Found` si no existe

---

## Pruebas recomendadas

Para validar completamente la API:

1. Crear varias reservas (POST)
2. Consultarlas todas (GET)
3. Consultar por ID existente y no existente
4. Actualizar una reserva
5. Eliminar una reserva

---

## Tecnologías usadas

* Java
* Spring Boot
* Spring Data JPA
* MariaDB
* Maven

---

## Autor

Javier Aldeguer Copete
