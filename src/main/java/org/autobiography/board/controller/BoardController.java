package org.autobiography.board.controller;

import lombok.RequiredArgsConstructor;
import org.autobiography.board.dto.PostDTO;
import org.autobiography.board.dto.api.CreatePostBody;
import org.autobiography.board.dto.api.CreatePostResponse;
import org.autobiography.board.dto.api.GetPostsResponse;
import org.autobiography.board.dto.api.UpdatePostBody;
import org.autobiography.board.service.BoardService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.CurrentSecurityContext;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller("/api/board")
@RequiredArgsConstructor
public class BoardController {
    private final BoardService boardService;

    @PostMapping("/")
    public ResponseEntity<CreatePostResponse> createPost(
            @CurrentSecurityContext(expression = "authentication.principal")
            Long userId,
            @RequestBody CreatePostBody body
    ) {
        long id = this.boardService.createPost(
                userId,
                body.question(),
                body.title(),
                body.content(),
                body.secret()
        );

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new CreatePostResponse(id));
    }

    @GetMapping("/")
    public ResponseEntity<GetPostsResponse> getAllPosts() {
        PostDTO[] posts = this.boardService.getAllPosts();
        return ResponseEntity.ok(new GetPostsResponse(posts));
    }

    @GetMapping("/my")
    public ResponseEntity<GetPostsResponse> getUserPosts(
            @CurrentSecurityContext(expression = "authentication.principal")
            Long userId
    ) {
        PostDTO[] posts = this.boardService.getUserPosts(userId);
        return ResponseEntity.ok(new GetPostsResponse(posts));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Void> updatePost(
            @PathVariable("id")
            long id,
            @CurrentSecurityContext(expression = "authentication.principal")
            Long userId,
            @RequestBody
            UpdatePostBody body
    ) {
        this.boardService.updatePost(
                id,
                userId,
                body.question(),
                body.title(),
                body.content(),
                body.secret()
        );

        return ResponseEntity.status(HttpStatus.RESET_CONTENT).build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePost(
            @PathVariable("id")
            long id,
            @CurrentSecurityContext(expression = "authentication.principal")
            Long userId
    ) {
        this.boardService.deletePost(id, userId);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}
