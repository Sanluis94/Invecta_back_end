package br.com.NoctisTI.Invecta.controller;

import br.com.NoctisTI.Invecta.dto.CustomerDTO;
import br.com.NoctisTI.Invecta.service.CustomerService;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CrudControllerTest {
    @Test
    void customerLookupUsesTheInjectedServiceAndReturnsNotFoundForMissingRecords() {
        CustomerDTO customer = new CustomerDTO();
        CustomerService service = new CustomerService() {
            @Override
            public Optional<CustomerDTO> findById(Long id) {
                return id == 10L ? Optional.of(customer) : Optional.empty();
            }
        };
        CustomerController controller = new CustomerController(service);

        assertEquals(customer, controller.getById(10L).getBody());
        assertEquals(HttpStatus.NOT_FOUND, controller.getById(11L).getStatusCode());
    }
}
