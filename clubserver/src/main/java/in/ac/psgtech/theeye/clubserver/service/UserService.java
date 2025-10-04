package in.ac.psgtech.theeye.clubserver.service;

import in.ac.psgtech.theeye.clubserver.model.User;
import in.ac.psgtech.theeye.clubserver.repository.UserRepository;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
public class UserService {

    private final UserRepository repo;

    public UserService(UserRepository repo) {
        this.repo = repo;
    }

    public Flux<User> findAll() {
        return repo.findAll();
    }

    public Mono<User> findById(String id) {
        return repo.findById(id);
    }

    public Mono<User> create(User user) {
        user.setId(null);
        return repo.save(user);
    }

    public Mono<User> update(String id, User user) {
        return repo.findById(id)
                .flatMap(existing -> {
                    existing.setName(user.getName());
                    existing.setEmail(user.getEmail());
                    return repo.save(existing);
                });
    }

    public Mono<Void> delete(String id) {
        return repo.deleteById(id);
    }
}
