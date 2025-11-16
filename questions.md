# Questions and Answers

## 1. Explain all the annotations used in this Spring Boot project

Below is a list of key annotations used in the project, along with their explanations:

### 1. `@SpringBootApplication`

- Marks the main class of a Spring Boot application.
- Combines `@Configuration`, `@EnableAutoConfiguration`, and `@ComponentScan`.
- Enables auto-configuration and component scanning.

### 2. `@Entity`

- Marks a class as a JPA entity (a table in the database).
- Used on the `Employee` class to map it to a database table.

### 3. `@Id`

- Marks a field as the primary key of the entity.
- Used on the `id` field in `Employee`.

### 4. `@GeneratedValue`

- Specifies how the primary key should be generated (e.g., auto-increment).
- Used with `strategy = GenerationType.IDENTITY` for auto-incrementing IDs.

### 5. `@Column`

- Used to specify column details (e.g., nullable) for entity fields.

### 6. `@Repository`

- Marks an interface as a Spring Data repository.
- Enables exception translation and component scanning for persistence layer.

### 7. `@Service`

- Marks a class as a service component in the service layer.
- Used for business logic and enables component scanning.

### 8. `@Autowired`

- Injects dependencies automatically by type.
- Used for constructor or field injection of beans (e.g., repositories, services).

### 9. `@RestController`

- Marks a class as a RESTful web controller.
- Combines `@Controller` and `@ResponseBody`.
- All methods return data (usually JSON) instead of a view.

### 10. `@RequestMapping`

- Maps HTTP requests to handler methods or classes.
- Used at the class level to define a base URL for all endpoints in the controller.

### 11. `@GetMapping`, `@PostMapping`, `@PutMapping`, `@DeleteMapping`

- Specialized versions of `@RequestMapping` for HTTP GET, POST, PUT, and DELETE methods.
- Used to map specific HTTP methods to handler methods.

### 12. `@PathVariable`

- Binds a method parameter to a URI template variable.
- Used to extract values from the URL (e.g., employee ID).

### 13. `@RequestBody`

- Binds the HTTP request body to a method parameter.
- Used to accept JSON input for creating or updating entities.

### 14. `@ResponseEntity`

- Represents the entire HTTP response (status, headers, body).
- Used for more control over the HTTP response returned by controller methods.

### 15. `@Configuration`

- Marks a class as a source of bean definitions.
- Used for configuration classes (e.g., data initialization).

### 16. `@Bean`

- Declares a bean to be managed by the Spring container.
- Used to define beans in configuration classes.

---

Let me know your next question or doubt, and it will be added here with a detailed answer!

## 2. Explain

```java
public interface EmployeeRepository extends JpaRepository<Employee, Long> {
}
```

### Explanation:

- `public interface EmployeeRepository ... {}`

  - This defines an interface named `EmployeeRepository`.
  - In Spring Data JPA, repository interfaces are used to abstract data access logic.

- `extends JpaRepository<Employee, Long>`

  - This means `EmployeeRepository` inherits from the `JpaRepository` interface provided by Spring Data JPA.
  - `JpaRepository<T, ID>` is a generic interface:
    - `T` is the entity type (`Employee` in this case).
    - `ID` is the type of the entity's primary key (`Long` for `Employee.id`).
  - By extending `JpaRepository`, `EmployeeRepository` automatically inherits many CRUD methods, such as:
    - `save(Employee entity)` — Save or update an employee
    - `findById(Long id)` — Find an employee by ID
    - `findAll()` — Get all employees
    - `deleteById(Long id)` — Delete an employee by ID
    - And more (paging, sorting, etc.)

- `@Repository`
  - This annotation (on the interface) marks it as a Spring Data repository bean, enabling exception translation and component scanning.

**Summary:**
You do not need to write any implementation code for basic CRUD operations. Spring Data JPA generates the implementation at runtime based on the interface and the entity type. You can also add custom query methods by defining method signatures in this interface.

## 3. How to implement pagination in a Spring Boot REST API (interview scenario)?

**Question:**
How can you implement a paginated endpoint for listing employees, and what is a typical interview scenario for this?

**Answer:**

In real-world applications, returning all records in a single API response is inefficient and can cause performance issues. Pagination allows clients to request data in chunks (pages), improving performance and user experience.

**Implementation in this project:**

- A new endpoint `/api/employees/paginated` was added.
- It accepts `page` and `size` as query parameters (e.g., `/api/employees/paginated?page=0&size=5`).
- The controller uses Spring Data's `Pageable` and `PageRequest` to fetch a page of employees.
- The service delegates to the repository's `findAll(Pageable pageable)` method, which is built-in with Spring Data JPA.

**Typical Interview Scenario:**
You may be asked to design an API that supports pagination for large datasets. You should:

- Expose query parameters for `page` and `size`.
- Return a `Page<T>` object, which includes content and metadata (total pages, total elements, etc.).
- Use Spring Data JPA's pagination support for efficient database queries.

**Sample endpoint usage:**

```
GET /api/employees/paginated?page=0&size=5
```

This returns the first 5 employees and pagination metadata.

## 4. Explain the H2 database related properties added in application.properties

**Question:**
What do the H2 database related properties in `application.properties` mean?

**Answer:**

Here are the H2 and JPA properties used in this project:

- `spring.datasource.url=jdbc:h2:mem:testdb`

  - Configures the datasource to use an in-memory H2 database named `testdb`.
  - Data is stored in memory and lost when the application stops.

- `spring.datasource.driverClassName=org.h2.Driver`

  - Specifies the JDBC driver class for H2.

- `spring.datasource.username=sa`

  - Sets the database username to `sa` (default for H2).

- `spring.datasource.password=`

  - Sets the database password (empty by default for H2 in-memory).

- `spring.jpa.database-platform=org.hibernate.dialect.H2Dialect`

  - Tells Hibernate to use the H2 SQL dialect for schema generation and queries.

- `spring.h2.console.enabled=true`

  - Enables the H2 web console for interactive database inspection.

- `spring.h2.console.path=/h2-console`

  - Sets the path to access the H2 console (http://localhost:8080/h2-console).

- `spring.jpa.hibernate.ddl-auto=update`
  - Tells Hibernate to automatically update the database schema to match the JPA entities on startup.
  - Useful for development; not recommended for production.

**Summary:**
These properties configure an in-memory H2 database for development and testing, enable the H2 web console, and ensure the schema is kept in sync with your entity classes automatically.

## 6. What dependencies are used for testing (JUnit, Mockito)?

**Question:**
What dependencies are added for writing and running JUnit test cases in this project?

**Answer:**

The following dependencies are included in the `pom.xml` for testing:

- `spring-boot-starter-test`
  - This is the main Spring Boot testing starter.
  - It includes JUnit Jupiter (JUnit 5), Mockito, Hamcrest, and other useful libraries for unit and integration testing.
  - Scope is set to `test`, so it is only used during test runs.

**Key libraries provided:**

- **JUnit Jupiter (JUnit 5):** For writing and running test cases (`@Test`, assertions, etc.).
- **Mockito:** For mocking dependencies and verifying interactions.
- **Spring Test:** For integration and context-based tests.

**Summary:**
You can write unit tests using JUnit and Mockito out of the box with Spring Boot projects by including `spring-boot-starter-test`.

## 5. Explain

```java
@Configuration
public class DataInitializer {
		@Bean
		CommandLineRunner initDatabase(EmployeeRepository repository) {
				return args -> {
						repository.save(new Employee("Alice Smith", "Senior Developer", "alice@example.com"));
						repository.save(new Employee("Bob Johnson", "Engineering Manager", "bob@example.com"));
						repository.save(new Employee("Carol White", "QA Lead", "carol@example.com"));
				};
		}
}
```

**Explanation:**

- `@Configuration`

  - Marks this class as a source of bean definitions for the Spring context.
  - Spring will process this class to register beans defined within it.

- `@Bean`

  - Marks the `initDatabase` method as a bean producer. The returned object will be managed by Spring.

- `CommandLineRunner initDatabase(EmployeeRepository repository)`

  - Declares a bean of type `CommandLineRunner`, which is a special Spring Boot interface.
  - Beans of this type are executed automatically after the application context is loaded.
  - The method receives an `EmployeeRepository` (injected by Spring) to interact with the database.

- `return args -> { ... }`
  - Returns a lambda that runs at application startup.
  - Inside, it saves three sample `Employee` objects to the database.

**Summary:**
This class is used to pre-populate the H2 database with sample data every time the application starts, which is useful for demos, development, and testing.
