package co.com.crediya.api.exceptions;

import co.com.crediya.usecase.user.exceptions.BusinessException;
import co.com.crediya.usecase.user.exceptions.UserNotFoundException;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import org.springframework.web.server.ServerWebInputException;
import org.springframework.web.server.WebExceptionHandler;
import reactor.core.publisher.Mono;

import static co.com.crediya.api.constants.ValidationMessages.INTERNAL_SERVER_ERROR;
import static co.com.crediya.api.constants.ValidationMessages.SERVER_WEB_INPUT_ERROR;

@Component
@Order(-2)
public class GlobalExceptionHandler implements WebExceptionHandler {

    @Override
    public Mono<Void> handle(ServerWebExchange exchange, Throwable ex) {

        HttpStatus status;
        String message = ex.getMessage();

        if (ex instanceof UserNotFoundException) {
            status = HttpStatus.NOT_FOUND;
        } else if (ex instanceof IllegalArgumentException) {
            status = HttpStatus.BAD_REQUEST;
        } else if (ex instanceof BusinessException) {
            status = HttpStatus.CONFLICT;
        } else if (ex instanceof ServerWebInputException) {
            status = HttpStatus.BAD_REQUEST;
            message = SERVER_WEB_INPUT_ERROR;
        } else {
            status = HttpStatus.INTERNAL_SERVER_ERROR;
            message = INTERNAL_SERVER_ERROR;
        }

        exchange.getResponse().setStatusCode(status);
        exchange.getResponse().getHeaders().setContentType(MediaType.APPLICATION_JSON);

        String body = String.format("{\"error\":\"%s\"}", message);

        return exchange.getResponse()
                .writeWith(Mono.just(exchange.getResponse()
                        .bufferFactory()
                        .wrap(body.getBytes())));
    }

}
