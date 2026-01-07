package org.autobiography.auth.options;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class EmailVerificationOptions {
    public final int CODE_LENGTH;
    public final long TIMEOUT;

    public EmailVerificationOptions(
            @Value("${email.verification.code_length}")
            int codeLength,
            @Value("${email.verification.timeout}")
            long timeout
    ) {
        this.CODE_LENGTH = codeLength;
        this.TIMEOUT = timeout;
    }
}
