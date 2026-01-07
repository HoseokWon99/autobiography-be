package org.autobiography.auth.dto;

import lombok.SneakyThrows;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;

import java.util.Collection;

public class UserAuthentication implements Authentication {
    private final UserInfo user;
    private boolean authenticated = true;

    public UserAuthentication(long userId, String accessToken) {
        this.user = new UserInfo(userId, accessToken);
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return null;
    }

    @Override
    public String getName() {
        return null;
    }

    @Override
    public UserInfo getDetails() {
        return this.user;
    }

    @Override
    public Long getPrincipal() {
        return this.user.id();
    }

    @Override
    public String getCredentials() {
        return this.user.accessToken();
    }

    @Override
    public boolean isAuthenticated() {
        return this.authenticated;
    }

    @SneakyThrows
    @Override
    public void setAuthenticated(boolean isAuthenticated) throws IllegalArgumentException {
        this.authenticated = isAuthenticated;
    }
}
