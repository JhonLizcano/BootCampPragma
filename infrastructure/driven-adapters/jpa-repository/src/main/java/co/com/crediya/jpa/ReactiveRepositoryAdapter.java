package co.com.crediya.jpa;

import co.com.crediya.jpa.entity.UserEntity;
import co.com.crediya.jpa.helper.ReactiveAdapterOperations;
import co.com.crediya.model.user.User;
import co.com.crediya.model.user.gateways.UserRepository;
import org.reactivecommons.utils.ObjectMapper;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.reactive.TransactionalOperator;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Repository
public class ReactiveRepositoryAdapter extends ReactiveAdapterOperations<User, UserEntity, Long, ReactiveRepository>
    implements UserRepository {

    private final TransactionalOperator txOperator;

    public ReactiveRepositoryAdapter(ReactiveRepository repository, ObjectMapper mapper,
                                     TransactionalOperator txOperator) {
        super(repository, mapper, d -> mapper.map(d, User.class));
        this.txOperator = txOperator;
    }


    @Override
    public Mono<User> saveUser(User user) {
        return repository.save(this.toData(user)).map(this::toEntity).as(txOperator::transactional);
    }

    @Override
    public Flux<User> getAllUsers() {
        return super.findAll().as(txOperator::transactional);
    }

    @Override
    public Mono<User> getUserByIdentification(Long identification) {
        return repository.findByIdentification(identification).map(this::toEntity);
    }

    @Override
    public Mono<Void> deleteUser(Long identification) {
        return repository.deleteById(identification).as(txOperator::transactional);
    }

    @Override
    public Mono<User> getUserByMail(String mail) {
        return repository.findByMail(mail).map(this::toEntity);
    }
}
