package org.autobiography.auth.service;

import jakarta.mail.MessagingException;

public interface SendCodeService {
    void sendCode(String to, String code) throws MessagingException;
}
