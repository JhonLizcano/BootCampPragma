package co.com.crediya.model.user.gateways;

import co.com.crediya.model.user.User;

import java.util.List;

public interface UserRepository {

    void saveUser(User user);
    List<User> getAllUsers();
    User getUserByIdentification(Long identification);
    User editUser(User user);
    void deleteUser(Long identification);

}
