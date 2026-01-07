package org.autobiography.users.domain;

import jakarta.persistence.*;
import lombok.*;
import org.autobiography.common.entity.EntityBase;
import org.autobiography.profiles.domain.Profile;

@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
public class User extends EntityBase {
    @Id
    @GeneratedValue
    @Setter(AccessLevel.NONE)
    private Long id;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String password;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String tel;

    @Column(nullable = false)
    private String birth;

    @OneToOne(fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    @JoinColumn(name = "profile_id")
    @Setter(AccessLevel.NONE)
    private Profile profile;

    @Builder
    public User(
            String email,
            String password,
            String name,
            String tel,
            String birth,
            Profile profile
    ) {
        this.email = email;
        this.password = password;
        this.name = name;
        this.tel = tel;
        this.birth = birth;
        this.profile = profile;
    }
}
