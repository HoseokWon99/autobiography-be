package org.autobiography.board.service;

import jakarta.annotation.Nullable;
import lombok.RequiredArgsConstructor;
import org.autobiography.board.domain.Post;
import org.autobiography.board.dto.PostDTO;
import org.autobiography.board.repository.PostsRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BoardServiceImpl implements BoardService {
    private final PostsRepository postsRepo;

    @Override
    public long createPost(
            long userId,
            String question,
            String title,
            String content,
            boolean secret
    ) {
        return this.postsRepo.save(
                Post.builder()
                        .userId(userId)
                        .question(question)
                        .title(title)
                        .content(content)
                        .secret(secret)
                        .build()
        ).getId();
    }

    @Override
    public PostDTO[] getAllPosts() {
        return toDTOArray(this.postsRepo.findAll());
    }

    @Override
    public PostDTO[] getUserPosts(long userId) {
        return toDTOArray(this.postsRepo.findAllByUserId(userId));
    }

    @Override
    public void updatePost(
            long id,
            long userId,
            @Nullable String question,
            @Nullable String title,
            @Nullable String content,
            @Nullable Boolean secret
    ) {
        Post post = this.loadPostToModify(id, userId);

        if (isNotBlank(question)) post.setQuestion(question);
        if (isNotBlank(title)) post.setTitle(title);
        if (isNotBlank(content)) post.setContent(content);
        if (secret != null) post.setSecret(secret);

        this.postsRepo.save(post);
    }

    @Override
    public void deletePost(long id, long userId) {
        Post post = this.loadPostToModify(id, userId);
        this.postsRepo.delete(post);
    }

    private Post loadPostToModify(long id, long userId) {

        Post post = this.postsRepo.findById(id)
                .orElseThrow(() -> new HttpClientErrorException(HttpStatus.NOT_FOUND));

        if (post.getUserId() != userId)
            throw new HttpClientErrorException(HttpStatus.FORBIDDEN);

        return post;
    }

    private static PostDTO[] toDTOArray(List<Post> posts) {
        PostDTO[] result = new PostDTO[posts.size()];
        int i = 0;

        for (Post post : posts) {
            result[i++] = new PostDTO(
                    post.getId(),
                    post.getQuestion(),
                    post.getTitle(),
                    post.getContent(),
                    post.getSecret(),
                    post.getCreatedAt()
            );
        }

        return result;
    }

    private static boolean isNotBlank(@Nullable String s) {
        return s != null && !s.isBlank();
    }
}
