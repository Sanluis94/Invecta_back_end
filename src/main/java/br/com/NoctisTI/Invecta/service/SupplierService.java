// SupplierService.java
package br.com.NoctisTI.Invecta.service;

import br.com.NoctisTI.Invecta.dto.SupplierDTO;
import br.com.NoctisTI.Invecta.entity.Supplier;
import br.com.NoctisTI.Invecta.mapper.SupplierMapper;
import br.com.NoctisTI.Invecta.repository.SQL.SupplierSQLRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SupplierService {

    @Autowired
    private SupplierSQLRepository supplierRepository;

    @Autowired
    private SupplierMapper supplierMapper;

    public List<SupplierDTO> findAll() {
        List<Supplier> suppliers = supplierRepository.findAll();
        return suppliers.stream().map(supplierMapper::toDTO).toList();
    }

    public Optional<SupplierDTO> findById(Long id) {
        return supplierRepository.findById(id).map(supplierMapper::toDTO);
    }

    public SupplierDTO create(SupplierDTO dto) {
        Supplier supplier = supplierMapper.toEntity(dto);
        return supplierMapper.toDTO(supplierRepository.save(supplier));
    }

    public SupplierDTO update(Long id, SupplierDTO dto) {
        Supplier supplier = supplierRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Fornecedor não encontrado"));
        supplier.setName(dto.getName());
        supplier.setEmail(dto.getEmail());
        supplier.setPhone(dto.getPhone());
        return supplierMapper.toDTO(supplierRepository.save(supplier));
    }

    public void delete(Long id) {
        supplierRepository.deleteById(id);
    }
}
