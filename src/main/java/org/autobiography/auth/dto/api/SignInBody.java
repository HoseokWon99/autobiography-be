package org.autobiography.auth.dto.api;

import jakarta.validation.constraints.NotNull;

public record SignInBody(
        @NotNull String email,
        @NotNull String password
) {}
