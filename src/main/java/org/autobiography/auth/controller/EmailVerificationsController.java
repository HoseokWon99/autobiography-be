package org.autobiography.auth.controller;

import jakarta.mail.MessagingException;
import lombok.RequiredArgsConstructor;
import org.autobiography.auth.dto.api.SendEmailBody;
import org.autobiography.auth.dto.api.SendEmailResponse;
import org.autobiography.auth.dto.api.VerifyEmailBody;
import org.autobiography.auth.service.EmailVerificationsService;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@Controller("/api/auth/email-verifications")
@RequiredArgsConstructor
public class EmailVerificationsController {
    private final EmailVerificationsService emailVerificationsService;

    @PostMapping("/send")
    public ResponseEntity<SendEmailResponse> sendEmail(
            @RequestBody SendEmailBody body
    ) throws MessagingException {
        String certKey = this.emailVerificationsService.sendCode(body.email());
        return ResponseEntity.ok(new SendEmailResponse(certKey));
    }

    @PostMapping("/verify")
    public ResponseEntity<Void> verifyEmail(
            @RequestBody VerifyEmailBody body
    ) {
        this.emailVerificationsService.verifyCode(body.certKey(), body.certCode());
        return ResponseEntity.ok().build();
    }
}
