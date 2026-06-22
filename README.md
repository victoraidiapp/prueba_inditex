# Prueba Inditex por Víctor Pérez Tapia

Microservicio Spring Boot que expone un endpoint REST pra la consulta de precios

## Características Principales

- **Arquitectura Hexagonal**: Separación clara entre dominio, aplicación e infraestructura
- **Spring Boot 3.4**: Última versión estable
- **Java 21**: LTS (Long Term Support)
- **Spring Data JPA + Hibernate**: Acceso a datos
- **MapStruct**: Mapeo de objetos entre capas
- **Lombok**: Reducción de código boilerplate
- **SLF4J + Logback**: Logging con request ID
- **Profiles**: Configuraciones por entorno (local, dev, prod)
- **H2 Database**: BD en memoria para desarrollo local

## Ejecución

### Requisitos Previos

- Java 21
- Maven 3.8+

### Compilación

```bash
mvn clean compile
```

### Ejecución en Entorno Local

```bash
# Perfil local por defecto (BD H2 en memoria)
mvn spring-boot:run 
```

## Metodología de desarrollo (Análisis, e implementación)
He comenzado el análisis partiendo del dominio y lógica de negocio. En este caso al ser una prueba, el dominio staba muy limitado a la entidad Precio y no exsitía ninguna regla de negocio. Estuve considerando tomar como tal la decisión de preferencia de precio pero decidí asumirla como una cuestión técnica (derivada del esquema de la base de datos) y no como una regla degocio que debiera existir e implementarse en la capa de dominio.
Definido el dominio, asumí un enfoque API first utilizando swagger para definir el microservicio. (El swagger se encuentra en la carpeta doc)
En este punto me gustaría destacar que he optado por un método GET con los paraámetros en el path por representar de forma más fidedigna el acceso al recurso y por una cuestión de versatilidad para futuras incorporaciones de otros métodos  (por ejemplo para listar todos los precios de una marca y producto)
Partiendo de la API he ido construyendo la implementación del microservicio. 
Para la validación del endpoint he optado por anotaciones.

He añadido algunos extras como la trazabilidad con requestId y el manejo de excepciones para devolver mensajes de error controlados

## Tests

He creado un pequeño suite de tests unitarios con mockito y junit5.
También he implementado un suite de tests de aceptación con cucumber.


Para ejecutar los tests:

```bash
mvn test
```

