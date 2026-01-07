package org.autobiography.auth.service;

import jakarta.mail.MessagingException;

public interface EmailVerificationsService {
    String sendCode(String email) throws MessagingException;
    void verifyCode(String id, String code);
}
