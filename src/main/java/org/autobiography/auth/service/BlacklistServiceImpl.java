package org.autobiography.auth.service;

import org.autobiography.auth.options.JwtOptions;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.time.Duration;

@Service
public class BlacklistServiceImpl implements BlacklistService {
    private final Duration timeout;
    private final RedisTemplate<String, Object> redis;

    public BlacklistServiceImpl(JwtOptions options, RedisTemplate<String, Object> redis) {
        this.timeout = Duration.ofMillis(options.ACCESS_EXP);
        this.redis = redis;
    }

    @Override
    public void add(String accessToken) {
        this.redis.opsForValue().set(accessToken, 0, this.timeout);
    }

    @Override
    public boolean exists(String accessToken) {
        return this.redis.hasKey(accessToken);
    }
}
