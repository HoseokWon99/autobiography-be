package org.autobiography.board.dto.api;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record CreatePostBody(
        @NotBlank
        String question,
        @NotBlank
        String title,
        @NotBlank
        String content,
        @NotNull
        Boolean secret
) {}
