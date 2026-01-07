package org.autobiography.auth.repository;

import org.autobiography.auth.domain.EmailVerification;
import org.springframework.data.repository.CrudRepository;

public interface EmailVerificationsRepository
        extends CrudRepository<EmailVerification, String> {}
