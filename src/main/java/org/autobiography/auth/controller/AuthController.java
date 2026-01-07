package org.autobiography.auth.controller;

import lombok.RequiredArgsConstructor;
import org.autobiography.auth.dto.TokenPair;
import org.autobiography.auth.dto.api.RenewBody;
import org.autobiography.auth.dto.api.RenewResponse;
import org.autobiography.auth.dto.api.SignInBody;
import org.autobiography.auth.dto.api.SignUpBody;
import org.autobiography.auth.service.AuthService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.CurrentSecurityContext;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@Controller("/api/auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthService authService;

    @PostMapping("/sign-up")
    public ResponseEntity<Void> signUp(
            @RequestBody SignUpBody body
    ) {
        this.authService.signUp(
                body.email(),
                body.password(),
                body.name(),
                body.tel(),
                body.birth(),
                body.nickname()
        );

        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @PostMapping("/sign-in")
    public ResponseEntity<TokenPair> signIn(
            @RequestBody SignInBody body
    ) {
        TokenPair tokens = this.authService.signIn(body.email(), body.password());
        return ResponseEntity.ok().body(tokens);
    }

    @PostMapping("/renew")
    public ResponseEntity<RenewResponse> renew(
            @RequestBody RenewBody body
    ) {
        String accessToken = this.authService.renew(body.refreshToken());

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new RenewResponse(accessToken));
    }

    @GetMapping("/sign-out")
    public ResponseEntity<Void> signOut(
            @CurrentSecurityContext(expression = "authentication.credentials")
            String accessToken
    ) {
        this.authService.signOut(accessToken);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/quit")
    public ResponseEntity<Void> quit(
            @CurrentSecurityContext(expression = "authentication.principal")
            long userId,
            @CurrentSecurityContext(expression = "authentication.credentials")
            String accessToken
    ) {
        this.authService.quit(userId, accessToken);
        return ResponseEntity.noContent().build();
    }
}
