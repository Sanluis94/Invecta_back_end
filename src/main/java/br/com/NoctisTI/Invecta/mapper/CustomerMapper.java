package br.com.NoctisTI.Invecta.mapper;

import br.com.NoctisTI.Invecta.dto.CustomerDTO;
import br.com.NoctisTI.Invecta.entity.Customer;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface CustomerMapper {
    CustomerMapper INSTANCE = Mappers.getMapper(CustomerMapper.class);
    CustomerDTO toDTO(Customer entity);
    Customer toEntity(CustomerDTO dto);
}