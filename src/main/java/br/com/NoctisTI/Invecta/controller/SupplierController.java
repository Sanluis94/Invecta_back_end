package br.com.NoctisTI.Invecta.controller;

import br.com.NoctisTI.Invecta.dto.CustomerDTO;
import br.com.NoctisTI.Invecta.dto.OrderDTO;
import br.com.NoctisTI.Invecta.dto.ProductDTO;
import br.com.NoctisTI.Invecta.dto.SupplierDTO;
import br.com.NoctisTI.Invecta.dto.UserDTO;
import br.com.NoctisTI.Invecta.service.CustomerService;
import br.com.NoctisTI.Invecta.service.OrderService;
import br.com.NoctisTI.Invecta.service.ProductService;
import br.com.NoctisTI.Invecta.service.SupplierService;
import br.com.NoctisTI.Invecta.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

/**
 * Controller for managing suppliers.
 */
@RestController
@RequestMapping("/api/suppliers")
@RequiredArgsConstructor
class SupplierController {
    private final SupplierService supplierService = new SupplierService();

    @GetMapping
    public ResponseEntity<List<SupplierDTO>> getAll() {
        return ResponseEntity.ok(supplierService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Optional<SupplierDTO>> getById(@PathVariable Long id) {
        return ResponseEntity.ok(supplierService.findById(id));
    }

    @PostMapping
    public ResponseEntity<SupplierDTO> create(@Valid @RequestBody SupplierDTO dto) {
        return ResponseEntity.ok(supplierService.create(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<SupplierDTO> update(@PathVariable Long id, @Valid @RequestBody SupplierDTO dto) {
        return ResponseEntity.ok(supplierService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        supplierService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
