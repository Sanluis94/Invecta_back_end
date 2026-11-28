package br.com.NoctisTI.Invecta.dto;

import jakarta.validation.Validation;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class OrderValidationTest {
    @Test
    void rejectsEmptyOrdersAndInvalidLineItems() {
        try (var factory = Validation.buildDefaultValidatorFactory()) {
            var validator = factory.getValidator();
            var order = new OrderDTO(null, 1L, LocalDate.of(2026, 1, 1), List.of());
            assertFalse(validator.validate(order).isEmpty());
            order.setItems(List.of(new OrderItemDTO(1L, 0, BigDecimal.ONE)));
            assertTrue(validator.validate(order).stream().anyMatch(v -> v.getPropertyPath().toString().equals("items[0].quantity")));
            order.setItems(List.of(new OrderItemDTO(1L, 2, BigDecimal.ZERO)));
            assertTrue(validator.validate(order).isEmpty());
        }
    }
}
