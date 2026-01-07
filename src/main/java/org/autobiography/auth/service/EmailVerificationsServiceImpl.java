package org.autobiography.auth.service;

import jakarta.mail.MessagingException;
import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import org.autobiography.auth.domain.EmailVerification;
import org.autobiography.auth.options.EmailVerificationOptions;
import org.autobiography.auth.repository.EmailVerificationsRepository;
import org.autobiography.users.repository.UsersRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;

import java.security.SecureRandom;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class EmailVerificationsServiceImpl implements EmailVerificationsService {
    private final EmailVerificationOptions options;
    private final UsersRepository usersRepo;
    private final EmailVerificationsRepository verificationsRepo;
    private final SendCodeService sendCodeService;

    @Override
    public String sendCode(String email) throws MessagingException {

        if (this.usersRepo.existsByEmail(email))
            throw new HttpClientErrorException(HttpStatus.CONFLICT);

        EmailVerification verifying = this.verificationsRepo.save(
                EmailVerification.builder()
                        .id(UUID.randomUUID().toString().replace("-", ""))
                        .email(email)
                        .code(this.generateCode())
                        .ttl(this.options.TIMEOUT)
                        .build()
        );

        this.sendCodeService.sendCode(verifying.getEmail(), verifying.getCode());
        return verifying.getId();
    }

    @Override
    public void verifyCode(String id, String code) {

        EmailVerification verification = this.verificationsRepo
                .findById(id)
                .orElseThrow(() -> new HttpClientErrorException(HttpStatus.REQUEST_TIMEOUT));

        if (!verification.getCode().equals(code))
            throw new HttpClientErrorException(HttpStatus.FORBIDDEN);
    }

    @SneakyThrows
    private String generateCode() {
        SecureRandom rand = SecureRandom.getInstanceStrong();
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < this.options.CODE_LENGTH; ++i)
            sb.append((char)(rand.nextInt(10) + 48));

        return sb.toString();
    }
}
