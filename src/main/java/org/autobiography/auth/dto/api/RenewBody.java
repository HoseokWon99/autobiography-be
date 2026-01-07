package org.autobiography.auth.dto.api;

import jakarta.validation.constraints.NotNull;

public record RenewBody(
        @NotNull String refreshToken
) {}
