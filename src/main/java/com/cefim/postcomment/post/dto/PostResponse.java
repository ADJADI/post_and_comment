package com.cefim.postcomment.post.dto;

import java.time.Instant;

public record PostResponse(
        Long id,
        String title,
        String content,
        Instant createdAt,
        Instant updatedAt
) {
}
