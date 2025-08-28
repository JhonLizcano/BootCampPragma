package co.com.crediya.api;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.ServerResponse;

import static org.springframework.web.reactive.function.server.RequestPredicates.*;
import static org.springframework.web.reactive.function.server.RouterFunctions.route;

@Configuration
public class RouterRest {

    @Bean
    public RouterFunction<ServerResponse> routerFunction(Handler handler) {
        return route(GET("/api/user/{identification}"), handler::listenGETUseCase)
                .andRoute(POST("/api/user/create"), handler::listenPOSTUseCase)
                .and(route(GET("/api/user/all"), handler::listenGETOtherUseCase))
                .andRoute(PUT("/api/user/edit"), handler::listenPOSTUseCase)
                .andRoute(DELETE("/api/user/{identification}"), handler::listenPOSTUseCase);
    }
}
