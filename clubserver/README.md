Clubserver - minimal User reactive CRUD

This project contains a minimal reactive CRUD example for a `User` entity using Spring WebFlux and Spring Data Reactive MongoDB.

Files added
- `model/User.java` - simple User document
- `repository/UserRepository.java` - ReactiveMongoRepository for User
- `service/UserService.java` - business logic (reactive)
- `controller/UserController.java` - REST endpoints under `/api/users`

Requirements
- Java 17 (project property is 17)
- A running MongoDB instance accessible from the application (reactive driver)

Run
1. Configure MongoDB connection in `src/main/resources/application.properties` (e.g. `spring.data.mongodb.uri=mongodb://localhost:27017/theeye`)
2. Use the Maven wrapper to build and run:

```bat
cd "D:\The EYE\clubserver\clubserver"
.\mvnw.cmd spring-boot:run
```

Endpoints
- GET /api/users - list users
- GET /api/users/{id} - get user
- POST /api/users - create user (JSON body)
- PUT /api/users/{id} - update user (JSON body)
- DELETE /api/users/{id} - delete user

Notes
- If you encounter Maven TLS errors when downloading dependencies (peer not authenticated), see the project root HELP.md or run Maven with SSL debug to diagnose and import corporate CA into the JDK truststore.
