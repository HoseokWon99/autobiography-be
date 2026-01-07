package org.autobiography.auth.dto.api;

import jakarta.validation.constraints.Email;

public record SendEmailBody(
        @Email
        String email
) {}
