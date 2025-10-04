package in.ac.psgtech.theeye.clubserver.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MongoHealthController {

    @Autowired
    private MongoTemplate mongoTemplate;

    @GetMapping("/mongo-health")
    public String checkMongo() {
        try {
            mongoTemplate.getDb().listCollectionNames().first();
            return "MongoDB Connection: OK";
        } catch (Exception e) {
            return "MongoDB Connection Error: " + e.getMessage();
        }
    }
}



