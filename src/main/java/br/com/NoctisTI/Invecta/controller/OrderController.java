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
 * Controller for managing orders.
 */
@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
class OrderController {
    private final OrderService orderService = new OrderService();

    @GetMapping
    public ResponseEntity<List<OrderDTO>> getAll() {
        return ResponseEntity.ok(orderService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Optional<OrderDTO>> getById(@PathVariable Long id) {
        return ResponseEntity.ok(orderService.findById(id));
    }

    @PostMapping
    public ResponseEntity<OrderDTO> create(@Valid @RequestBody OrderDTO dto) {
        return ResponseEntity.ok(orderService.create(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<OrderDTO> update(@PathVariable Long id, @Valid @RequestBody OrderDTO dto) {
        return ResponseEntity.ok(orderService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        orderService.delete(id);
        return ResponseEntity.noContent().build();
    }
}