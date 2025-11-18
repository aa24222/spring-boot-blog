# Spring Boot Blog Application

## Prerequisites
* JDK 21
* Docker and Docker Compose
* PostgreSQL

Install JDK, Maven using [SDKMAN](https://sdkman.io/)

```shell
curl -s "https://get.sdkman.io" | bash
source "$HOME/.sdkman/bin/sdkman-init.sh"
sdk install java 21.0.1-tem
sdk install maven
```

**Verify the prerequisites**

```shell
java -version
docker info
docker compose version
```
## Database Configuration
This project uses PostgreSQL running in a Docker container, with automatic schema management via Flyway migrations.

## How it Works

**`compose.yaml`** - Defines the PostgreSQL Docker container:
- Starts PostgreSQL 16 in an isolated container
- Exposes port 5432 for local connections
- Configures database credentials and initial database name
- Persists data in a Docker volume so it survives container restarts

**`pom.xml`** - Defines the Java dependencies needed to connect and manage the database:
- `spring-boot-starter-data-jpa` - Provides JPA/Hibernate for object-relational mapping
- `postgresql` driver - Enables Spring Boot to communicate with PostgreSQL
- `flyway-core` - Handles database migrations and schema versioning automatically

**`application.properties`** - Configures the connection between Spring Boot and PostgreSQL:
- Database URL, username, and password
- Flyway settings for automatic migration execution

**Run the Application**
```shell
# Start database
docker compose up -d

# Run your Spring Boot app
./mvnw spring-boot:run

# Or in Windows
mvnw.cmd spring-boot:run

# To stop PostgreSQL when done
docker compose down
```
Open: http://localhost:8080


## Features

- Blog post management with slug-based URLs
- Comments system for posts
- User authentication and login page
- Responsive modern UI with Bulma CSS framework
- PostgreSQL database running in Docker
- Automated database migrations with Flyway
- Seeded test data for development
- MVC architecture (Model-View-Controller)
- Thymeleaf templating with reusable layouts
- Spring Data JPA for database operations
- RESTful URL structure
- DevTools for quick reload during development

## Tech Stack
* Java
* Spring Boot
* Spring Data JPA
* Spring Security
* PostgreSQL
* Flyway
* Thymeleaf
* JUnit 5
* Testcontainers
* Docker, Docker Compose

## Acknowledgements 
This project expands upon the Spring Boot tutorial by [SivaLabs](https://github.com/sivaprasadreddy/spring-boot-from-zero-to-hero).