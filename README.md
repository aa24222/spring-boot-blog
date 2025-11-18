# Spring Boot From Zero To Hero

## Prerequisites
* JDK 21
* Docker and Docker Compose
* Your favourite IDE (Recommended: [IntelliJ IDEA](https://www.jetbrains.com/idea/))
* PostgreSQL

Install JDK, Maven using [SDKMAN](https://sdkman.io/)

```shell
$ curl -s "https://get.sdkman.io" | bash
$ source "$HOME/.sdkman/bin/sdkman-init.sh"
$ sdk install java 21.0.1-tem
$ sdk install maven
```

**Verify the prerequisites**

```shell
$ java -version
$ docker info
$ docker compose version
```
**Run the Application**
```shell
# Start database
$ docker compose up -d

# Run your Spring Boot app
$ ./mvnw spring-boot:run

# Or in Windows
$ mvnw.cmd spring-boot:run
```

## Tech Stack:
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