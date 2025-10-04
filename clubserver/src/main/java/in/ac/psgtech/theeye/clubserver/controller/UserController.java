package in.ac.psgtech.theeye.clubserver.controller;

import in.ac.psgtech.theeye.clubserver.model.User;
import in.ac.psgtech.theeye.clubserver.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping(path = "/api/users", produces = MediaType.APPLICATION_JSON_VALUE)
public class UserController {

    private final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }

    @GetMapping
    public Flux<User> all() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Mono<User> getById(@PathVariable String id) {
        return service.findById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Mono<User> create(@RequestBody User user) {
        return service.create(user);
    }

    @PutMapping("/{id}")
    public Mono<User> update(@PathVariable String id, @RequestBody User user) {
        return service.update(id, user);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public Mono<Void> delete(@PathVariable String id) {
        return service.delete(id);
    }
    // Endpoint to check MongoDB connection status
    @GetMapping("/mongo-status")
    public Mono<String> mongoStatus() {
        String connectionString = "mongodb+srv://thangarajsurya001:Ntsn03062005@centralisedserver.juatj1z.mongodb.net/?retryWrites=true&w=majority&appName=CentralisedServer";
        com.mongodb.ServerApi serverApi = com.mongodb.ServerApi.builder()
                .version(com.mongodb.ServerApiVersion.V1)
                .build();
        com.mongodb.MongoClientSettings settings = com.mongodb.MongoClientSettings.builder()
                .applyConnectionString(new com.mongodb.ConnectionString(connectionString))
                .serverApi(serverApi)
                .build();
        try (com.mongodb.client.MongoClient mongoClient = com.mongodb.client.MongoClients.create(settings)) {
            try {
                mongoClient.getDatabase("admin").runCommand(new org.bson.Document("ping", 1));
                System.out.println("MongoDB connection successful.");
                return Mono.just("MongoDB is connected");
            } catch (com.mongodb.MongoException e) {
                System.out.println("MongoDB connection failed: " + e.getMessage());
                return Mono.just("MongoDB is NOT connected");
            }
        } catch (Exception e) {
            System.out.println("MongoDB client error: " + e.getMessage());
            return Mono.just("MongoDB is NOT connected");
        }
    }
}
