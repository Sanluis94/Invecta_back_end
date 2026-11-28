package br.com.NoctisTI.Invecta.exception;

import org.junit.jupiter.api.Test;
import org.springframework.core.MethodParameter;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.validation.BeanPropertyBindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.context.request.ServletWebRequest;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;

class GlobalExceptionHandlerTest {
    static void endpoint(Object payload) {}

    @Test
    void returnsFieldErrorsWithSpringSixValidationHook() throws Exception {
        var binding = new BeanPropertyBindingResult(new Object(), "order");
        binding.addError(new FieldError("order", "items[0].quantity", "Must be positive"));
        var parameter = new MethodParameter(getClass().getDeclaredMethod("endpoint", Object.class), 0);
        var exception = new MethodArgumentNotValidException(parameter, binding);
        var result = new GlobalExceptionHandler().handleMethodArgumentNotValid(
                exception, new HttpHeaders(), HttpStatus.BAD_REQUEST,
                new ServletWebRequest(new MockHttpServletRequest()));
        assertEquals(HttpStatus.BAD_REQUEST, result.getStatusCode());
        assertEquals(Map.of("items[0].quantity", "Must be positive"), ((Map<?, ?>) result.getBody()).get("errors"));
    }
}
