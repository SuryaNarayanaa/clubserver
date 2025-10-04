package in.ac.psgtech.theeye.clubserver.repository;

import in.ac.psgtech.theeye.clubserver.model.User;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends ReactiveMongoRepository<User, String> {
}
