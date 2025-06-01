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
 * Controller for managing users.
 */
@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
class UserController {
    private final UserService userService = new UserService();

    @GetMapping
    public ResponseEntity<List<UserDTO>> getAll() {
        return ResponseEntity.ok(userService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Optional<UserDTO>> getById(@PathVariable Long id) {
        return ResponseEntity.ok(userService.findById(id));
    }

    @PostMapping
    public ResponseEntity<UserDTO> create(@Valid @RequestBody UserDTO dto) {
        return ResponseEntity.ok(userService.create(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<UserDTO> update(@PathVariable Long id, @Valid @RequestBody UserDTO dto) {
        return ResponseEntity.ok(userService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        userService.delete(id);
        return ResponseEntity.noContent().build();
    }
}

