package co.com.crediya.api;

import org.springdoc.core.annotations.RouterOperation;
import org.springdoc.core.annotations.RouterOperations;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.RouterFunctions;
import org.springframework.web.reactive.function.server.ServerResponse;

import static org.springframework.web.reactive.function.server.RequestPredicates.*;
import static org.springframework.web.reactive.function.server.RouterFunctions.route;

@Configuration
public class RouterRest {

    @Bean
    @RouterOperations({
            @RouterOperation(
                    path = "/api/user/{identification}",
                    produces = { "application/json" },
                    beanClass = Handler.class,
                    beanMethod = "listenGetUserByIdentification"
            ),
            @RouterOperation(
                    path = "/api/user/create",
                    produces = { "application/json" },
                    beanClass = Handler.class,
                    beanMethod = "listenSaveUser"
            ),
            @RouterOperation(
                    path = "/api/user/all",
                    produces = { "application/json" },
                    beanClass = Handler.class,
                    beanMethod = "listenGetAllUsers"
            ),
            @RouterOperation(
                    path = "/api/user/edit",
                    produces = { "application/json" },
                    beanClass = Handler.class,
                    beanMethod = "listenUpdateUser"
            ),
            @RouterOperation(
                    path = "/api/user/{identification}",
                    produces = { "application/json" },
                    beanClass = Handler.class,
                    beanMethod = "listenDeleteUser"
            )
    })
    public RouterFunction<ServerResponse> routerFunction(Handler handler) {
        return RouterFunctions.route()
                .GET("/api/user/{identification:[0-9]+}", handler::listenGetUserByIdentification)
                .POST("/api/user/create", handler::listenSaveUser)
                .GET("/api/user/all", handler::listenGetAllUsers)
                .PUT("/api/user/edit", handler::listenUpdateUser)
                .DELETE("/api/user/{identification}", handler::listenDeleteUser)
                .build();
    }
}
