package org.autobiography.auth.options;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class JwtOptions {
    public final String SECRET;
    public final long ACCESS_EXP;
    public final long REFRESH_EXP;

    public JwtOptions(
            @Value("jwt.secret") String secret,
            @Value("jwt.access_exp") long accessExp,
            @Value("jwt.refresh_exp") long refreshExp
    ) {
        this.SECRET = secret;
        this.ACCESS_EXP = accessExp;
        this.REFRESH_EXP = refreshExp;
    }
}
