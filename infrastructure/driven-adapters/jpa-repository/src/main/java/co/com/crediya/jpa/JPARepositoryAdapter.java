package co.com.crediya.jpa;

import co.com.crediya.jpa.entity.UserEntity;
import co.com.crediya.jpa.exception.UserNotFoundException;
import co.com.crediya.jpa.helper.AdapterOperations;
import co.com.crediya.model.user.User;
import co.com.crediya.model.user.gateways.UserRepository;
import org.reactivecommons.utils.ObjectMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class JPARepositoryAdapter extends AdapterOperations<User, UserEntity, Long, JPARepository>
    implements UserRepository
{

    public JPARepositoryAdapter(JPARepository repository, ObjectMapper mapper) {
        super(repository, mapper, d -> mapper.map(d, User.class));
    }

    @Override
    public void saveUser(User user) {
        repository.save(toData(user));
    }

    @Override
    public List<User> getAllUsers() {
        return toList(repository.findAll());
    }

    @Override
    public User getUserByIdentification(Long identification) {
        return toEntity(repository.findByIdentification(identification).orElseThrow(UserNotFoundException::new));
    }

    @Override
    public User editUser(User user) {
        UserEntity savedUser =
                repository.findByIdentification(user.getIdentification()).orElseThrow(UserNotFoundException::new);
        UserEntity editedUser = new UserEntity(savedUser.getIdentification(), user.getName(), user.getLastname(),
                user.getBirthdate(), user.getAddress(), user.getPhone(), user.getMail(), user.getSalary());
        return toEntity(repository.save(editedUser));
    }

    @Override
    public void deleteUser(Long identification) {
        UserEntity deletedUser =
                repository.findByIdentification(identification).orElseThrow(UserNotFoundException::new);
        repository.deleteById(deletedUser.getIdentification());
    }
}
