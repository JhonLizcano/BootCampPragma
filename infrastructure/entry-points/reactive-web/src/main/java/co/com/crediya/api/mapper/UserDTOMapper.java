package co.com.crediya.api.mapper;

import co.com.crediya.api.dto.CreateUserDTO;
import co.com.crediya.api.dto.EditUserDTO;
import co.com.crediya.api.dto.UserDTO;
import co.com.crediya.model.user.User;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface UserDTOMapper {

    UserDTO toResponse(User user);
    List<UserDTO> toResponseList(List<User> users);
    User toModel(CreateUserDTO createUserDTO);
    User toModel(EditUserDTO editUserDTO);

}
