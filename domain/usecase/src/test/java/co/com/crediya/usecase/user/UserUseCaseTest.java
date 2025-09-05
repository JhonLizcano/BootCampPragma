package co.com.crediya.usecase.user;

import co.com.crediya.model.user.User;
import co.com.crediya.model.user.gateways.UserRepository;
import co.com.crediya.usecase.user.exceptions.BusinessException;
import co.com.crediya.usecase.user.exceptions.UserNotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import java.math.BigDecimal;
import java.time.LocalDate;

import static co.com.crediya.usecase.user.constants.BussinessMessages.USERS_NOT_FOUND;
import static co.com.crediya.usecase.user.constants.BussinessMessages.USER_ALREADY_EXISTS;
import static co.com.crediya.usecase.user.constants.BussinessMessages.USER_NOT_FOUND;
import static co.com.crediya.usecase.user.constants.BussinessMessages.USER_SAME_MAIL;

@ExtendWith(MockitoExtension.class)
public class UserUseCaseTest {

    private static final Long ID = 1L;
    private static final Long IDENTIFICATION = 123L;
    private static final String NAME = "FAKE_NAME";
    private static final String LASTNAME = "FAKE_LASTNAME";
    private static final String ADDRESS = "FAKE_ADDRESS";
    private static final Integer PHONE = 123456789;
    private static final String MAIL = "FAKE_MAIL@FAKE_DOMAIN.COM";

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private UserUseCase userUseCase;

    private User testUser;

    @BeforeEach
    void setUp() {
        testUser = User.builder()
                .id(ID)
                .identification(IDENTIFICATION)
                .name(NAME)
                .lastname(LASTNAME)
                .birthdate(LocalDate.of(1984, 2, 24))
                .address(ADDRESS)
                .phone(PHONE)
                .mail(MAIL)
                .salary(new BigDecimal(150000))
                .build();
    }

    @Test
    void saveUser_shouldSaveSuccessfully_whenNoConflicts() {
        Mockito.when(userRepository.getUserByIdentification(testUser.getIdentification())).thenReturn(Mono.empty());
        Mockito.when(userRepository.getUserByMail(testUser.getMail())).thenReturn(Mono.empty());
        Mockito.when(userRepository.saveUser(testUser)).thenReturn(Mono.just(testUser));

        StepVerifier.create(userUseCase.saveUser(testUser)).expectNext(testUser).verifyComplete();
    }

    @Test
    void saveUser_shouldFail_whenIdentificationExists() {
        Mockito.when(userRepository.getUserByIdentification(testUser.getIdentification()))
                .thenReturn(Mono.just(testUser));
        Mockito.when(userRepository.getUserByMail(testUser.getMail())).thenReturn(Mono.empty());

        StepVerifier.create(userUseCase.saveUser(testUser)).expectErrorMatches(throwable ->
                        throwable instanceof BusinessException && throwable.getMessage().equals(USER_ALREADY_EXISTS))
                .verify();
    }

    @Test
    void saveUser_shouldFail_whenMailExists() {
        Mockito.when(userRepository.getUserByIdentification(testUser.getIdentification())).thenReturn(Mono.empty());
        Mockito.when(userRepository.getUserByMail(testUser.getMail())).thenReturn(Mono.just(testUser));

        StepVerifier.create(userUseCase.saveUser(testUser)).expectErrorMatches(throwable ->
                        throwable instanceof BusinessException && throwable.getMessage().equals(USER_SAME_MAIL))
                .verify();
    }

    @Test
    void getAllUsers_shouldReturnUsers_whenUsersExist() {
        Mockito.when(userRepository.getAllUsers()).thenReturn(Flux.just(testUser));

        StepVerifier.create(userUseCase.getAllUsers()).expectNext(testUser).verifyComplete();
    }

    @Test
    void getAllUsers_shouldFail_whenNoUsersFound() {
        Mockito.when(userRepository.getAllUsers()).thenReturn(Flux.empty());

        StepVerifier.create(userUseCase.getAllUsers()).expectErrorMatches(throwable ->
                        throwable instanceof UserNotFoundException && throwable.getMessage().equals(USERS_NOT_FOUND))
                .verify();
    }

    @Test
    void getUserByIdentification_shouldReturnUser_whenExists() {
        Long identification = 123456789L;
        Mockito.when(userRepository.getUserByIdentification(identification)).thenReturn(Mono.just(testUser));

        StepVerifier.create(userUseCase.getUserByIdentification(identification)).expectNext(testUser).verifyComplete();
    }

    @Test
    void getUserByIdentification_shouldFail_whenNotFound() {
        Long identification = 999999999L;
        Mockito.when(userRepository.getUserByIdentification(identification)).thenReturn(Mono.empty());

        StepVerifier.create(userUseCase.getUserByIdentification(identification))
                .expectErrorMatches(throwable ->
                        throwable instanceof UserNotFoundException && throwable.getMessage().equals(USER_NOT_FOUND))
                .verify();
    }

    @Test
    void editUser_shouldFail_whenUserNotFound() {
        Mockito.when(userRepository.getUserByIdentification(testUser.getIdentification())).thenReturn(Mono.empty());

        StepVerifier.create(userUseCase.editUser(testUser)).expectErrorMatches(throwable ->
                        throwable instanceof UserNotFoundException && throwable.getMessage().equals(USER_NOT_FOUND))
                .verify();
    }

    @Test
    void editUser_shouldFail_whenMailAlreadyExists() {
        Mockito.when(userRepository.getUserByIdentification(testUser.getIdentification()))
                .thenReturn(Mono.just(testUser));
        Mockito.when(userRepository.getUserByMail(testUser.getMail())).thenReturn(Mono.just(testUser));

        StepVerifier.create(userUseCase.editUser(testUser)).expectErrorMatches(throwable ->
                        throwable instanceof BusinessException && throwable.getMessage().equals(USER_SAME_MAIL))
                .verify();
    }

    @Test
    void editUser_shouldUpdate_whenUserExistsAndMailNotTaken() {
        Mockito.when(userRepository.getUserByIdentification(testUser.getIdentification()))
                .thenReturn(Mono.just(testUser));
        Mockito.when(userRepository.getUserByMail(testUser.getMail())).thenReturn(Mono.empty());
        Mockito.when(userRepository.saveUser(testUser)).thenReturn(Mono.just(testUser));

        StepVerifier.create(userUseCase.editUser(testUser)).expectNext(testUser).verifyComplete();
    }

    @Test
    void deleteUser_shouldFail_whenUserNotFound() {
        Mockito.when(userRepository.getUserByIdentification(testUser.getIdentification())).thenReturn(Mono.empty());

        StepVerifier.create(userUseCase.deleteUser(testUser.getIdentification()))
                .expectErrorMatches(throwable ->
                        throwable instanceof BusinessException && throwable.getMessage().equals(USER_NOT_FOUND))
                .verify();
    }

    @Test
    void deleteUser_shouldSucceed_whenUserExists() {
        Mockito.when(userRepository.getUserByIdentification(testUser.getIdentification()))
                .thenReturn(Mono.just(testUser));
        Mockito.when(userRepository.deleteUser(testUser.getIdentification())).thenReturn(Mono.empty());

        StepVerifier.create(userUseCase.deleteUser(testUser.getIdentification())).verifyComplete();
    }

}
