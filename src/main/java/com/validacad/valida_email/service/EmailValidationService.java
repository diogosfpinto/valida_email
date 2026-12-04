package com.validacad.valida_email.service;

import jakarta.validation.Validator;
import jakarta.validation.constraints.Email;
import org.springframework.stereotype.Service;

@Service
public class EmailValidationService {

    private final Validator validator;

    public EmailValidationService(Validator validator) {
        this.validator = validator;
    }

    public boolean isValid(Object value) {
        if (!(value instanceof String email) || email.isBlank()) {
            return false;
        }

        return validator.validate(new EmailCandidate(email)).isEmpty();
    }

    private record EmailCandidate(@Email String email) {
    }
}
