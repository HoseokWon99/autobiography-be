package org.autobiography.profiles.dto.api;

import jakarta.annotation.Nullable;

public record UpdateProfileBody(
        @Nullable
        String nickname,
        @Nullable
        String bio,
        @Nullable
        String avatar
) {}
