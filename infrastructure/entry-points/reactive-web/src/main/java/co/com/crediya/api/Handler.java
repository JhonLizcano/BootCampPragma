package co.com.crediya.api;

import co.com.crediya.api.dto.CreateUserDTO;
import co.com.crediya.api.dto.EditUserDTO;
import co.com.crediya.api.dto.UserDTO;
import co.com.crediya.api.mapper.UserDTOMapper;
import co.com.crediya.usecase.user.UserUseCase;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validator;
import lombok.RequiredArgsConstructor;
import org.mapstruct.factory.Mappers;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;


import java.util.Set;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class Handler {

    private static final UserDTOMapper mapper = Mappers.getMapper(UserDTOMapper.class);

    private static final String IDENTIFICATION = "identification";

    private final Validator validator;
    private final ObjectMapper objectMapper;

    private final UserUseCase userUseCase;

    public Mono<ServerResponse> listenGetUserByIdentification(ServerRequest serverRequest) {
        Long identification = Long.valueOf(serverRequest.pathVariable(IDENTIFICATION));

        return userUseCase.getUserByIdentification(identification)
                .map(mapper::toResponse)
                .flatMap(userDTO -> ServerResponse.ok()
                        .contentType(MediaType.APPLICATION_JSON)
                        .bodyValue(userDTO));
    }

    public Mono<ServerResponse> listenSaveUser(ServerRequest serverRequest) {
        return serverRequest.bodyToMono(CreateUserDTO.class)
                .flatMap(this::validate)
                .map(mapper::toModel)
                .flatMap(userUseCase::saveUser)
                .flatMap(savedUser -> ServerResponse.ok().build());
    }

    public Mono<ServerResponse> listenGetAllUsers(ServerRequest serverRequest) {
        return ServerResponse.ok()
                .contentType(MediaType.APPLICATION_JSON)
                .body(userUseCase.getAllUsers().map(mapper::toResponse), UserDTO.class);
    }

    public Mono<ServerResponse> listenUpdateUser(ServerRequest serverRequest) {
        return serverRequest.bodyToMono(EditUserDTO.class)
                .flatMap(this::validate)
                .map(mapper::toModel)
                .flatMap(userUseCase::saveUser)
                .flatMap(updated ->
                        ServerResponse.ok().contentType(MediaType.APPLICATION_JSON).bodyValue(updated));
    }

    public Mono<ServerResponse> listenDeleteUser(ServerRequest serverRequest) {
        Long identification = Long.valueOf(serverRequest.pathVariable(IDENTIFICATION));

        return userUseCase.deleteUser(identification)
                .then(ServerResponse.noContent().build());
    }

    // Validación reactiva de DTOs
    private <T> Mono<T> validate(T object) {
        Set<ConstraintViolation<T>> violations = validator.validate(object);
        if (violations.isEmpty()) {
            return Mono.just(object);
        } else {
            String errorMessage = violations.stream()
                    .map(ConstraintViolation::getMessage)
                    .collect(Collectors.joining(", "));
            return Mono.error(new IllegalArgumentException(errorMessage));
        }
    }

}
