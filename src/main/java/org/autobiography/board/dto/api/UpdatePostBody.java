package org.autobiography.board.dto.api;

import jakarta.annotation.Nullable;

public record UpdatePostBody(
        @Nullable
        String question,
        @Nullable
        String title,
        @Nullable
        String content,
        @Nullable
        Boolean secret
) {}
