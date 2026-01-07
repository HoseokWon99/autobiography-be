package org.autobiography.board.dto;

import java.time.LocalDateTime;

public record PostDTO(
   Long id,
   String question,
   String title,
   String content,
   Boolean secret,
   LocalDateTime createdAt
) {}
