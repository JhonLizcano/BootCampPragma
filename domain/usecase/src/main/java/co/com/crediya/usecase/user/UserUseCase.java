package co.com.crediya.usecase.user;

import co.com.crediya.model.user.User;
import co.com.crediya.model.user.gateways.UserRepository;
import lombok.RequiredArgsConstructor;

import java.util.List;

@RequiredArgsConstructor
public class UserUseCase {

    private final UserRepository userRepository;

    public void saveUser(User user) {
        userRepository.saveUser(user);
    }

    public List<User> getAllUsers() {
        return userRepository.getAllUsers();
    }

    public User getUserByIdentification(Long identification) {
        return userRepository.getUserByIdentification(identification);
    }

    public User editUser(User user) {
        return userRepository.editUser(user);
    }

    public void deleteUser(Long identification) {
        userRepository.deleteUser(identification);
    }

}
