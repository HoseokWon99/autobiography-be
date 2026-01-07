package org.autobiography.board.domain;

import jakarta.persistence.*;
import lombok.*;
import org.autobiography.common.entity.EntityBase;
import org.autobiography.users.domain.User;

@Entity
@Table(name = "boards")
@Getter
@Setter
@NoArgsConstructor
public class Post extends EntityBase {
    @Id
    @GeneratedValue
    @Setter(AccessLevel.NONE)
    private Long id;

    @Column(name = "user_id", nullable = false)
    @Setter(AccessLevel.NONE)
    private Long userId;

    @Column(nullable = false)
    private String question;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false)
    private String content;

    @Column(nullable = false)
    private Boolean secret;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;

    @Builder
    public Post(
            Long userId,
            String question,
            String title,
            String content,
            Boolean secret
    ) {
        this.userId = userId;
        this.question = question;
        this.title = title;
        this.content = content;
        this.secret = secret;
    }
}
