package org.autobiography.auth.service;

import lombok.RequiredArgsConstructor;
import org.autobiography.auth.dto.TokenPair;
import org.autobiography.profiles.domain.Profile;
import org.autobiography.users.domain.User;
import org.autobiography.users.repository.UsersRepository;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {
    private final UsersRepository usersRepo;
    private final BCryptPasswordEncoder bcrypt;
    private final JwtService jwtService;
    private final BlacklistService blacklistService;

    @Override
    public void signUp(
            String email,
            String password,
            String name,
            String tel,
            String birth,
            String nickname
    ) {
        if (this.usersRepo.existsByEmail(email))
            throw new HttpClientErrorException(HttpStatus.CONFLICT);

        User user = User.builder()
                .email(email)
                .password(this.bcrypt.encode(password))
                .name(name)
                .tel(tel)
                .birth(birth)
                .profile(new Profile(nickname))
                .build();

        this.usersRepo.save(user);
    }

    @Override
    public TokenPair signIn(String email, String password) {

        User user = this.usersRepo.findByEmail(email)
                .orElseThrow(() -> new HttpClientErrorException(HttpStatus.FORBIDDEN));

        if (!this.bcrypt.matches(password, user.getPassword()))
            throw new HttpClientErrorException(HttpStatus.FORBIDDEN);

        return new TokenPair(
                this.jwtService.generateAccessToken(user.getId()),
                this.jwtService.generateRefreshToken(user.getId())
        );
    }

    @Override
    public String renew(String refreshToken) {
        long userId = this.jwtService.parseToken(refreshToken);
        return this.jwtService.generateAccessToken(userId);
    }

    @Override
    public void signOut(String accessToken) {
        this.blacklistService.add(accessToken);
    }

    @Override
    public void quit(long userId, String accessToken) {
        this.usersRepo.deleteById(userId);
        this.blacklistService.add(accessToken);
    }
}
