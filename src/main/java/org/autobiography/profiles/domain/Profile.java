package org.autobiography.profiles.domain;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.autobiography.common.entity.EntityBase;

@Entity
@Table(name = "profiles")
@Getter
@Setter
@NoArgsConstructor
public class Profile extends EntityBase {
    @Id
    @GeneratedValue
    @Setter(AccessLevel.NONE)
    private Long id;

    @Column(nullable = false)
    private String nickname;

    @Column
    private String bio;

    @Column
    @Lob
    private String avatar;

    public Profile(String nickname) {
        this.nickname = nickname;
    }
}
