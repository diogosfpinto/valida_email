package com.validacad.valida_email.service;

import jakarta.validation.Validation;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class EmailValidationServiceTests {

    @Test
    void validatesSyntaxAndRejectsBlankOrNonTextValues() {
        try (ValidatorFactory factory = Validation.buildDefaultValidatorFactory()) {
            EmailValidationService service = new EmailValidationService(factory.getValidator());

            assertTrue(service.isValid("person+tag@example.co.uk"));
            assertFalse(service.isValid("not-an-email"));
            assertFalse(service.isValid(""));
            assertFalse(service.isValid(null));
            assertFalse(service.isValid(42));
        }
    }
}
