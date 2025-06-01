package br.com.NoctisTI.Invecta.service;

import br.com.NoctisTI.Invecta.dto.ProductDTO;
import br.com.NoctisTI.Invecta.entity.Product;
import br.com.NoctisTI.Invecta.exception.ResourceNotFoundException;
import br.com.NoctisTI.Invecta.mapper.ProductMapper;
import br.com.NoctisTI.Invecta.repository.SQL.ProductSQLRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductSQLRepository productRepository;
    private final ProductMapper productMapper;

    public List<ProductDTO> findAll() {
        return productRepository.findAll().stream()
                .map(productMapper::toDTO)
                .toList();
    }

    public Optional<ProductDTO> findById(Long id) {
        return productRepository.findById(id)
                .map(productMapper::toDTO);
    }

    public ProductDTO create(ProductDTO dto) {
        Product product = productMapper.toEntity(dto);
        return productMapper.toDTO(productRepository.save(product));
    }

    public ProductDTO update(Long id, ProductDTO dto) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Produto com ID " + id + " não encontrado"));
        product.setName(dto.getName());
        product.setUnitPrice(dto.getUnitPrice());
        product.setQuantity(dto.getQuantity());
        product.setDescription(dto.getDescription());
        return productMapper.toDTO(productRepository.save(product));
    }

    public void delete(Long id) {
        if (!productRepository.existsById(id)) {
            throw new ResourceNotFoundException("Produto com ID " + id + " não encontrado");
        }
        productRepository.deleteById(id);
    }
}