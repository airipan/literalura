# Literalura 📚

Aplicación de consola en **Java 17 + Spring Boot** para buscar libros en la API [Gutendex](https://gutendex.com/) y guardarlos en PostgreSQL.

---

## Tecnologías

- Java 17  
- Spring Boot 3.x  
- Maven  
- PostgreSQL  
- Spring Data JPA  
- Jackson  

---

## Funcionalidades

1. Buscar libro por título y guardarlo en la base de datos.  
2. Listar todos los libros.  
3. Listar todos los autores.  
4. Listar autores vivos en un año específico.  
5. Listar libros por idioma.  

---

## Estructura del proyecto

literalura/
├─ src/main/java/com/literalura/
│ ├─ LiteraluraApplication.java
│ ├─ model/
│ │ ├─ Autor.java
│ │ └─ Libro.java
│ ├─ repository/
│ │ ├─ AutorRepository.java
│ │ └─ LibroRepository.java
│ └─ service/
│ └─ GutendexClient.java
├─ src/main/resources/
│ └─ application.properties
└─ pom.xml

yaml
Copy
Edit

---

## Configuración

1. Crear base de datos en PostgreSQL:
```sql
CREATE DATABASE literalura;
Configurar usuario y contraseña en application.properties:

properties
Copy
Edit
spring.datasource.url=jdbc:postgresql://localhost:5432/literalura
spring.datasource.username=postgres
spring.datasource.password=TU_PASSWORD
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
Compilar y ejecutar:

bash
Copy
Edit
mvn clean install
mvn spring-boot:run
Uso
Al ejecutar, el menú de consola muestra:

markdown
Copy
Edit
1. Buscar libro por título
2. Listar todos los libros
3. Listar todos los autores
4. Listar autores vivos en un año
5. Listar libros por idioma
0. Salir
Ejemplo: Buscar un libro por título (Don Quijote) lo consulta en Gutendex, lo guarda en la base de datos y muestra la información.

