package com.cefim.postcomment.comment.dto;

import java.time.Instant;

public record CommentResponse(
        Long id,
        String content,
        Long postId,
        Instant createdAt
) {
}
