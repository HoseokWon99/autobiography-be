package org.autobiography.board.service;

import jakarta.annotation.Nullable;
import org.autobiography.board.dto.PostDTO;

public interface BoardService {
    long createPost(
            long userId,
            String question,
            String title,
            String content,
            boolean secret
    );

    PostDTO[] getAllPosts();
    PostDTO[] getUserPosts(long userId);

    void updatePost(
            long id,
            long userId,
            @Nullable
            String question,
            @Nullable
            String title,
            @Nullable
            String content,
            @Nullable
            Boolean secret
    );

    void deletePost(long id, long userId);
}
