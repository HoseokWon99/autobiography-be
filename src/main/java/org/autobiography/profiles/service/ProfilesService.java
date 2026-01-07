package org.autobiography.profiles.service;

import jakarta.annotation.Nullable;
import org.autobiography.profiles.dto.ProfileDTO;

public interface ProfilesService {
    ProfileDTO getProfile(long id);

    void updateProfile(
            long id,
            @Nullable String nickname,
            @Nullable String bio,
            @Nullable String avatar
    );
}
