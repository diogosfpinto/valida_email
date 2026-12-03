package com.validacad.valida_email.api;

import com.validacad.valida_email.service.EmailValidationService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/emails")
public class EmailValidationController {

    private final EmailValidationService emailValidationService;

    public EmailValidationController(EmailValidationService emailValidationService) {
        this.emailValidationService = emailValidationService;
    }

    @PostMapping("/validate")
    public List<EmailValidationResult> validate(@RequestBody List<Object> emails) {
        return emails.stream()
                .map(email -> new EmailValidationResult(email, emailValidationService.isValid(email)))
                .toList();
    }
}
