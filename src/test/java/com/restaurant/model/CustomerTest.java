package com.restaurant.model;

import com.restaurant.exception.ValidationException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CustomerTest {

    @Test
    void constructor_withValidData_createsCustomer() {
        Customer customer = new Customer("C1", "Cansu");
        assertEquals("Cansu", customer.getName());
    }

    @Test
    void constructor_withBlankId_throwsValidationException() {
        assertThrows(ValidationException.class, () -> new Customer("", "Cansu"));
    }

    @Test
    void constructor_withNullName_throwsValidationException() {
        assertThrows(ValidationException.class, () -> new Customer("C1", null));
    }
}
