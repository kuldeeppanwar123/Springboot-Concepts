# Springboot-Concepts

A topic-wise learning repository of Spring Boot and Java backend concepts.  
Each folder is an independent mini-project focused on one concept.

## Tech Stack

- Java
- Servlet API
- Spring Core
- Spring MVC
- Spring Boot
- Maven
- Hibernate
- JDBC
- JPA


## Topics Covered

| Module | Focus |
| --- | --- |
| `SpringCore` | IoC container and dependency injection basics |
| `BeanInitialization` | `@PostConstruct` and init methods |
| `BeanLifecyle` | Bean lifecycle hooks and destroy callbacks |
| `BeanScope` | Singleton, prototype, and other bean scopes |
| `CicularDependency` | Circular dependency reproduction and resolution |
| `XMLConfig` | Spring configuration with XML |
| `MavenDemo` | Maven structure, lifecycle, and dependencies |
| `DemoLib` | Creating and consuming a custom JAR library |
| `Servlets` | Servlet fundamentals and request handling |
| `SpringMVC` | Dispatcher servlet, controllers, and view resolution |
| `JDBC` | Spring JDBC Template basics |
| `SpringJDBC` | Database interaction with Spring JDBC |
| `SpringbootCore` | Spring Boot starters and auto-configuration |
| `SpringbootCore2` | Advanced Boot config, profiles, and conditional beans |
| `Profiles` | Environment-specific profile setup |
| `Filters` | Servlet filters and `OncePerRequestFilter` |
| `CRUD` | RESTful CRUD with Spring Boot + JPA |
| `JdkDynamicProxy` | JDK dynamic proxy and `InvocationHandler` |
| `AOP` / `AOPImpl*` | AOP concepts, pointcuts, advice, and custom annotations |
| `Design Pattern` | Common GoF patterns in Spring context |
| `Hibernate` | Hibernate ORM mappings and converters |
| `HibernateInternals` | Persistence context and entity operations |
| `JpaRelationships` | One-to-one, one-to-many, and many-to-many mappings |
| `Tomcat` | Local servlet deployment setup |

## How to Run Any Module

1. Open terminal in repository root.
2. Move into any topic directory:

   ```bash
   cd "<module-folder>"
   ```

3. Run with Maven wrapper:

   ```bash
   ./mvnw spring-boot:run
   ```

4. Run tests:

   ```bash
   ./mvnw test
   ```

## Repository Structure

- Root contains concept-wise folders.
- Each folder has its own `pom.xml` and source code under `src/`.
- Most projects include Maven Wrapper (`mvnw`, `mvnw.cmd`) for consistent builds.

