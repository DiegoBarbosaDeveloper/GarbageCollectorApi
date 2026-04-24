package co.edu.ustavillavo.garbage_collector.mapper;

import co.edu.ustavillavo.garbage_collector.dto.response.AuthResponse;
import co.edu.ustavillavo.garbage_collector.dto.response.UserResponse;
import co.edu.ustavillavo.garbage_collector.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface UserMapper {

    @Mapping(target = "role", expression = "java(user.getRole().name())")
    @Mapping(target = "token", ignore = true)
    @Mapping(target = "message", ignore = true)
    AuthResponse toAuthResponse(User user);

    @Mapping(target = "role", expression = "java(user.getRole().name())")
    UserResponse toUserResponse(User user);
}