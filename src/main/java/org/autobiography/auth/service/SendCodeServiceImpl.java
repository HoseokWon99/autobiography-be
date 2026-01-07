package org.autobiography.auth.service;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.Context;

import java.nio.charset.StandardCharsets;
import java.util.Locale;

@Service
@RequiredArgsConstructor
public class SendCodeServiceImpl implements SendCodeService {
    private static final String SUBJECT = "자서전 앱 인증코드";
    private static final String HTML_FILE = "verification-code.html";
    private final JavaMailSender mailSender;
    private final TemplateEngine templateEngine;

    @Override
    public void sendCode(String to, String code) throws MessagingException {
        MimeMessage msg = this.mailSender.createMimeMessage();

        MimeMessageHelper helper = new MimeMessageHelper(msg, true, StandardCharsets.UTF_8.name());
        helper.setTo(to);
        helper.setSubject(SUBJECT);
        helper.setText(this.makeContent(code), true);

        this.mailSender.send(msg);
    }

    private String makeContent(String code) {
        Context ctx = new Context(Locale.getDefault());
        ctx.setVariable("code", code);
        return this.templateEngine.process(HTML_FILE, ctx);
    }
}
