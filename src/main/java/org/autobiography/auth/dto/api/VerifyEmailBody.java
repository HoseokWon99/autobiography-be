package org.autobiography.auth.dto.api;

import jakarta.validation.constraints.NotNull;

public record VerifyEmailBody(
   @NotNull
   String certKey,
   @NotNull
   String certCode
) {}
