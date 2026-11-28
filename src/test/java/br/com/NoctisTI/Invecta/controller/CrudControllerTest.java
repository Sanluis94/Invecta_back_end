package br.com.NoctisTI.Invecta.controller;

import br.com.NoctisTI.Invecta.dto.CustomerDTO;
import br.com.NoctisTI.Invecta.service.CustomerService;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class CrudControllerTest {
    @Test
    void customerLookupUsesTheInjectedServiceAndReturnsNotFoundForMissingRecords() {
        CustomerService service = mock(CustomerService.class);
        CustomerController controller = new CustomerController(service);
        CustomerDTO customer = new CustomerDTO();
        when(service.findById(10L)).thenReturn(Optional.of(customer));
        when(service.findById(11L)).thenReturn(Optional.empty());

        assertEquals(customer, controller.getById(10L).getBody());
        assertEquals(HttpStatus.NOT_FOUND, controller.getById(11L).getStatusCode());
    }
}
