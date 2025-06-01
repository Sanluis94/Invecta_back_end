package br.com.NoctisTI.Invecta.mapper;

import br.com.NoctisTI.Invecta.dto.OrderItemDTO;
import br.com.NoctisTI.Invecta.entity.OrderItem;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface OrderItemMapper {

    @Mapping(source = "product.id", target = "productId")
    OrderItemDTO toDTO(OrderItem orderItem);

    @Mapping(source = "productId", target = "product.id")
    OrderItem toEntity(OrderItemDTO dto);
}
