package org.autobiography.auth.service;

public interface BlacklistService {
    void add(String accessToken);
    boolean exists(String accessToken);
}
