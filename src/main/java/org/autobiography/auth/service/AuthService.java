package org.autobiography.auth.service;

import org.autobiography.auth.dto.TokenPair;

public interface AuthService {
    void signUp(
            String email,
            String password,
            String name,
            String tel,
            String birth,
            String nickname
    );

    TokenPair signIn(String email, String password);
    String renew(String refreshToken);
    void signOut(String accessToken);
    void quit(long userId, String accessToken);
}
