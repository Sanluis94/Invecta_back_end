package br.com.NoctisTI.Invecta.mapper;

import br.com.NoctisTI.Invecta.dto.OrderDTO;
import br.com.NoctisTI.Invecta.entity.Order;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface OrderMapper {
    OrderMapper INSTANCE = Mappers.getMapper(OrderMapper.class);
    OrderDTO toDTO(Order entity);
    Order toEntity(OrderDTO dto);
}