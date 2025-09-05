package co.com.crediya.api.mapper;

import co.com.crediya.api.dto.CreateUserDTO;
import co.com.crediya.api.dto.EditUserDTO;
import co.com.crediya.api.dto.UserDTO;
import co.com.crediya.model.user.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface UserDTOMapper {

    @Mapping(target = "birthdate", source = "birthdate", dateFormat = "dd/MM/yyyy")
    UserDTO toResponse(User user);

    @Mapping(target = "birthdate", source = "birthdate", dateFormat = "dd/MM/yyyy")
    User toModel(CreateUserDTO createUserDTO);

    @Mapping(target = "birthdate", source = "birthdate", dateFormat = "dd/MM/yyyy")
    User toModel(EditUserDTO editUserDTO);

}
