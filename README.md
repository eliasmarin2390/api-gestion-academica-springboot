# API REST de Estudiantes y Cursos

Proyecto universitario desarrollado con Java, Spring Boot, Spring Web MVC, Spring Data JPA, Hibernate y base de datos relacional PostgreSQL.

## Objetivo

Crear una API REST funcional para gestionar cursos y estudiantes, aplicando Programacion Orientada a Objetos, Analisis y Diseno Orientado a Objetos, programacion modular y persistencia con JPA/Hibernate.

## Tecnologias

- Java 17
- Spring Boot 4
- Spring Web MVC
- Spring Data JPA
- Hibernate
- PostgreSQL
- Maven

## Ejecucion

```bash
./mvnw spring-boot:run
```

En Windows:

```bash
mvnw.cmd spring-boot:run
```

La API queda disponible en:

```text
http://localhost:8080
```

Base de datos PostgreSQL requerida:

```text
Nombre de la base de datos: universidad_db
URL JDBC: jdbc:postgresql://localhost:5432/universidad_db
Usuario configurado: postgres
Password configurado: postgres
```

Crear la base de datos en PostgreSQL:

```sql
CREATE DATABASE universidad_db;
```

## Estructura del proyecto

```text
src/main/java/ni/edu/uam/apisprinboot
|-- controller
|-- dto
|-- entity
|-- exception
|-- repository
|-- service
|-- ApisprinbootApplication.java
```

## Logica ADOO, POO y modular

Desde ADOO se identificaron dos entidades principales: `Curso` y `Estudiante`. Un curso representa una asignatura o grupo academico, mientras que un estudiante representa una persona matriculada en un curso.

Desde POO, cada entidad encapsula sus atributos con modificadores `private`, constructores, getters y setters. La relacion entre objetos se expresa con JPA: un `Curso` tiene muchos `Estudiante` y cada `Estudiante` pertenece a un solo `Curso`.

Desde programacion modular, el proyecto se separa por responsabilidades:

- `entity`: clases persistentes y relaciones JPA.
- `repository`: acceso a datos mediante Spring Data JPA.
- `service`: reglas de negocio y coordinacion entre repositorios.
- `controller`: endpoints REST.
- `dto`: objetos de entrada y salida para no exponer directamente las entidades.
- `exception`: manejo centralizado de errores.

## Endpoints

### Cursos

| Metodo | URL | Descripcion |
| --- | --- | --- |
| POST | `/api/cursos` | Crear curso |
| GET | `/api/cursos` | Listar cursos |
| GET | `/api/cursos/{id}` | Obtener curso por ID |
| PUT | `/api/cursos/{id}` | Actualizar curso |
| DELETE | `/api/cursos/{id}` | Eliminar curso |

### Estudiantes

| Metodo | URL | Descripcion |
| --- | --- | --- |
| POST | `/api/estudiantes` | Crear estudiante |
| GET | `/api/estudiantes` | Listar estudiantes |
| GET | `/api/estudiantes/{id}` | Obtener estudiante por ID |
| PUT | `/api/estudiantes/{id}` | Actualizar estudiante |
| DELETE | `/api/estudiantes/{id}` | Eliminar estudiante |

## Pruebas en Postman

### 1. Crear un curso

- Metodo HTTP: `POST`
- URL: `http://localhost:8080/api/cursos`
- Body JSON:

```json
{
  "nombre": "Programacion Orientada a Objetos",
  "codigo": "POO-101",
  "descripcion": "Curso introductorio de POO con Java"
}
```

- Resultado esperado: `201 Created` con el curso creado y su `id`.

### 2. Listar cursos

- Metodo HTTP: `GET`
- URL: `http://localhost:8080/api/cursos`
- Body JSON: no aplica.
- Resultado esperado: `200 OK` con una lista de cursos.

### 3. Crear un estudiante asociado a un curso

- Metodo HTTP: `POST`
- URL: `http://localhost:8080/api/estudiantes`
- Body JSON:

```json
{
  "nombre": "Maria",
  "apellido": "Lopez",
  "email": "maria.lopez@correo.com",
  "edad": 20,
  "cursoId": 1
}
```

- Resultado esperado: `201 Created` con el estudiante creado y el curso asociado.

### 4. Listar estudiantes

- Metodo HTTP: `GET`
- URL: `http://localhost:8080/api/estudiantes`
- Body JSON: no aplica.
- Resultado esperado: `200 OK` con una lista de estudiantes y su curso asociado.

### 5. Actualizar un estudiante

- Metodo HTTP: `PUT`
- URL: `http://localhost:8080/api/estudiantes/1`
- Body JSON:

```json
{
  "nombre": "Maria Fernanda",
  "apellido": "Lopez",
  "email": "maria.fernanda.lopez@correo.com",
  "edad": 21,
  "cursoId": 1
}
```

- Resultado esperado: `200 OK` con los datos actualizados.

### 6. Eliminar un estudiante

- Metodo HTTP: `DELETE`
- URL: `http://localhost:8080/api/estudiantes/1`
- Body JSON: no aplica.
- Resultado esperado: `204 No Content`.

## Guia para documentar el proyecto en PDF

### 1. Portada

Incluir:

- Nombre de la universidad.
- Nombre de la asignatura.
- Titulo: API REST de Gestion de Estudiantes y Cursos.
- Nombre del estudiante.
- Nombre del docente.
- Fecha de entrega.

### 2. Descripcion breve del proyecto

Explicar que el sistema permite registrar, consultar, actualizar y eliminar cursos y estudiantes mediante servicios REST. Tambien debe mencionarse que existe una relacion de muchos a uno entre estudiantes y cursos.

### 3. Objetivo general

Desarrollar una API REST con Spring Boot para gestionar estudiantes y cursos, aplicando POO, ADOO, programacion modular y persistencia relacional con JPA/Hibernate.

### 4. Tecnologias utilizadas

Describir Java 17, Spring Boot, Spring Web MVC, Spring Data JPA, Hibernate, PostgreSQL, Maven y Postman.

### 5. Explicacion de la logica ADOO, POO y programacion modular aplicada

Incluir la identificacion de entidades, responsabilidades, encapsulamiento, constructores, getters, setters, relacion entre objetos y separacion por capas.

### 6. Descripcion de entidades y relacion

Explicar:

- `Curso`: contiene id, nombre, codigo, descripcion y una lista de estudiantes.
- `Estudiante`: contiene id, nombre, apellido, email, edad y curso asociado.
- Relacion: un curso puede tener varios estudiantes, y un estudiante pertenece a un curso.

### 7. Capturas requeridas de Postman

Agregar capturas de:

- Crear curso.
- Listar cursos.
- Crear estudiante asociado a curso.
- Listar estudiantes.
- Actualizar estudiante.
- Eliminar estudiante.

### 8. Enlace del repositorio publico de GitHub

Agregar el enlace del repositorio despues de subir el proyecto, por ejemplo:

```text
https://github.com/usuario/api-estudiantes-cursos
```

### 9. Conclusion

Redactar una conclusion breve indicando que el proyecto demuestra el uso de Spring Boot para construir APIs REST, la aplicacion de POO y ADOO, y la persistencia de datos mediante JPA/Hibernate.
