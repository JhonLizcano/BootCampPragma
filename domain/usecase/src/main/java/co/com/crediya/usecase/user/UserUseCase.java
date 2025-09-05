package co.com.crediya.usecase.user;

import co.com.crediya.model.user.User;
import co.com.crediya.model.user.gateways.UserRepository;
import co.com.crediya.usecase.user.exceptions.BusinessException;
import co.com.crediya.usecase.user.exceptions.UserNotFoundException;
import co.com.crediya.usecase.user.validator.FieldValidator;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import static co.com.crediya.usecase.user.constants.BussinessMessages.USERS_NOT_FOUND;
import static co.com.crediya.usecase.user.constants.BussinessMessages.USER_ALREADY_EXISTS;
import static co.com.crediya.usecase.user.constants.BussinessMessages.USER_NOT_FOUND;
import static co.com.crediya.usecase.user.constants.BussinessMessages.USER_SAME_MAIL;

@RequiredArgsConstructor
public class UserUseCase {

    private final UserRepository userRepository;

    public Mono<User> saveUser(User user) {
        return FieldValidator.validateBirthDate(user.getBirthdate())
                .then(FieldValidator.validateSalary(user.getSalary()))
                .then(userRepository.getUserByIdentification(user.getIdentification())
                        .flatMap(__ -> Mono.<User>error(new BusinessException(USER_ALREADY_EXISTS)))
                        .switchIfEmpty(userRepository.getUserByMail(user.getMail())
                                .flatMap(__ -> Mono.error(new BusinessException(USER_SAME_MAIL)))))
                .switchIfEmpty(Mono.defer(() -> userRepository.saveUser(user)));
    }

    public Flux<User> getAllUsers() {
        return userRepository.getAllUsers()
                .switchIfEmpty(Mono.error(new UserNotFoundException(USERS_NOT_FOUND)));
    }

    public Mono<User> getUserByIdentification(Long identification) {
        return userRepository.getUserByIdentification(identification)
                .switchIfEmpty(Mono.error(new UserNotFoundException(USER_NOT_FOUND)));
    }

    public Mono<User> editUser(User user) {
        return FieldValidator.validateBirthDate(user.getBirthdate())
                .then(FieldValidator.validateSalary(user.getSalary()))
                .then(userRepository.getUserByIdentification(user.getIdentification())
                        .flatMap(existing -> userRepository.getUserByMail(user.getMail())
                                .flatMap(existingByMail -> Mono.<User>error(new BusinessException(USER_SAME_MAIL)))
                                .switchIfEmpty(Mono.defer(() -> userRepository.saveUser(user))))
                        .switchIfEmpty(Mono.error(new UserNotFoundException(USER_NOT_FOUND))));
    }

    public Mono<Void> deleteUser(Long identification) {
        return userRepository.getUserByIdentification(identification)
                .switchIfEmpty(Mono.error(new BusinessException(USER_NOT_FOUND)))
                .flatMap(existing -> userRepository.deleteUser(identification));
    }

}
