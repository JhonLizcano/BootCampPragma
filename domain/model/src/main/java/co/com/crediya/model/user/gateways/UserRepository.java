package co.com.crediya.model.user.gateways;

import co.com.crediya.model.user.User;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface UserRepository {

    Mono<User> saveUser(User user);
    Flux<User> getAllUsers();
    Mono<User> getUserByIdentification(Long identification);
    Mono<Void> deleteUser(Long identification);
    Mono<User> getUserByMail(String mail);

}
