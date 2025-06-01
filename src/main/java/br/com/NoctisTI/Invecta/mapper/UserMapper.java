package br.com.NoctisTI.Invecta.mapper;

import br.com.NoctisTI.Invecta.dto.UserDTO;
import br.com.NoctisTI.Invecta.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface UserMapper {
    UserMapper INSTANCE = Mappers.getMapper(UserMapper.class);
    UserDTO toDTO(User entity);
    User toEntity(UserDTO dto);
}
