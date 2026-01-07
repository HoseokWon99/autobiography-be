package org.autobiography.profiles.controller;

import lombok.RequiredArgsConstructor;
import org.autobiography.profiles.dto.ProfileDTO;
import org.autobiography.profiles.dto.api.UpdateProfileBody;
import org.autobiography.profiles.service.ProfilesService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.CurrentSecurityContext;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

@Controller("/api/profiles")
@RequiredArgsConstructor
public class ProfilesController {
    private final ProfilesService profilesService;

    @GetMapping("/{id}")
    public ResponseEntity<ProfileDTO> getProfile(
            @PathVariable("id")
            long id
    ) {
        return ResponseEntity
                .ok(this.profilesService.getProfile(id));
    }

    @PatchMapping("/")
    public ResponseEntity<Void> updateProfile(
            @CurrentSecurityContext(expression = "authentication.principal")
            Long id,
            @RequestBody
            UpdateProfileBody body
    ) {
        this.profilesService.updateProfile(
                id,
                body.nickname(),
                body.bio(),
                body.avatar()
        );

        return ResponseEntity.status(HttpStatus.RESET_CONTENT).build();
    }
}
