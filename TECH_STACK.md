# Tech Stack

| Layer              | Technology                              |
|--------------------|-----------------------------------------|
| Runtime            | Java 17                                 |
| Framework          | Spring Boot 3.2.5                       |
| API Style          | REST (JSON)                             |
| Persistence        | Spring Data JPA / Hibernate             |
| Database (dev)     | H2 In-Memory (`jdbc:h2:mem:dentalchartdb`) |
| Validation         | spring-boot-starter-validation (Jakarta) |
| Boilerplate        | Lombok (`@Data`)                        |
| Build Tool         | Maven (with wrapper)                    |
| Testing            | JUnit 5 + Spring Boot Test              |

## Dependencies (`pom.xml`)

| Dependency                          | Scope    | Purpose                            |
|-------------------------------------|----------|------------------------------------|
| spring-boot-starter-web             | compile  | REST API (embedded Tomcat, Jackson)|
| spring-boot-starter-data-jpa        | compile  | JPA / Hibernate ORM                |
| spring-boot-starter-validation      | compile  | Bean Validation (`@Valid`)         |
| com.h2database:h2                   | runtime  | In-memory database (dev)           |
| org.projectlombok:lombok            | optional | Getters/setters/constructors       |
| spring-boot-starter-test            | test     | JUnit 5, Mockito, Spring Test      |

## Configuration (`application.properties`)

| Property                          | Value                           |
|-----------------------------------|---------------------------------|
| `server.port`                     | `8080`                          |
| `spring.datasource.url`           | `jdbc:h2:mem:dentalchartdb`    |
| `spring.jpa.hibernate.ddl-auto`   | `update`                        |
| `spring.h2.console.enabled`       | `true`                          |
| `spring.jpa.show-sql`             | `true`                          |

## Scripts

```bash
# Run the application
./mvnw spring-boot:run

# Run tests
./mvnw test

# Build
./mvnw clean package
```
