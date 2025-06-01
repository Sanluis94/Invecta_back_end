package br.com.NoctisTI.Invecta.mapper;

import br.com.NoctisTI.Invecta.dto.ProductDTO;
import br.com.NoctisTI.Invecta.entity.Product;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface ProductMapper {
    
    ProductMapper INSTANCE = Mappers.getMapper(ProductMapper.class);

    ProductDTO toDTO(Product product);

    Product toEntity(ProductDTO dto);
}
