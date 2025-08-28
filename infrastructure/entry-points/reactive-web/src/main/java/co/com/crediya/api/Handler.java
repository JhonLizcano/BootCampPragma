package co.com.crediya.api;

import co.com.crediya.api.dto.CreateUserDTO;
import co.com.crediya.api.dto.UserDTO;
import co.com.crediya.api.mapper.UserDTOMapper;
import co.com.crediya.usecase.user.UserUseCase;
import lombok.RequiredArgsConstructor;
import org.mapstruct.factory.Mappers;
import org.springframework.stereotype.Component;
import org.springframework.util.ObjectUtils;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
public class Handler {

    private static final UserDTOMapper mapper = Mappers.getMapper(UserDTOMapper.class);

    private final UserUseCase userUseCase;
    //private  final UseCase2 useCase2;

    public Mono<Void> saveUser(ServerRequest serverRequest) {
        Long createdUserIdentification = serverRequest.bodyToMono(CreateUserDTO.class).block().identification();
        UserDTO createdUser =
                mapper.toResponse(userUseCase.getUserByIdentification(createdUserIdentification));
        if(ObjectUtils.isEmpty(createdUser)) {
            Mono<CreateUserDTO> userMono = serverRequest.bodyToMono(CreateUserDTO.class);
            return userMono.flatMap(user -> userUseCase.saveUser(mapper.toModel(userMono.block())))
                    .flatMap(savedUser -> ServerResponse.ok().bodyValue(savedUser))
        }
    }

    public Mono<ServerResponse> listenGETOtherUseCase(ServerRequest serverRequest) {
        // useCase2.logic();
        return ServerResponse.ok().bodyValue("");
    }

    public Mono<ServerResponse> listenPOSTUseCase(ServerRequest serverRequest) {
        // useCase.logic();
        return ServerResponse.ok().bodyValue("");
    }
}
