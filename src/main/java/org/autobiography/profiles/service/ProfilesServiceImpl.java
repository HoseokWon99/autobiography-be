package org.autobiography.profiles.service;

import jakarta.annotation.Nullable;
import lombok.RequiredArgsConstructor;
import org.autobiography.profiles.domain.Profile;
import org.autobiography.profiles.dto.ProfileDTO;
import org.autobiography.profiles.repository.ProfilesRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;

@Service
@RequiredArgsConstructor
public class ProfilesServiceImpl implements ProfilesService {
    private final ProfilesRepository profilesRepo;

    @Override
    public ProfileDTO getProfile(long id) {

        Profile profile = this.profilesRepo.findById(id)
                .orElseThrow(() -> new HttpClientErrorException(HttpStatus.NOT_FOUND));

        return new ProfileDTO(profile.getNickname(), profile.getBio(), profile.getAvatar());
    }

    @Override
    public void updateProfile(
            long id,
            @Nullable String nickname,
            @Nullable String bio,
            @Nullable String avatar
    ) {
        Profile profile = this.profilesRepo.findById(id)
                .orElseThrow(() -> new HttpClientErrorException(HttpStatus.FORBIDDEN));

        if (nickname != null) profile.setNickname(nickname);
        if (bio != null) profile.setBio(bio);
        if (avatar != null) profile.setAvatar(avatar);

        this.profilesRepo.save(profile);
    }

}
