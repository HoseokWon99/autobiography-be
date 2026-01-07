package org.autobiography.profiles.repository;

import org.autobiography.profiles.domain.Profile;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProfilesRepository extends JpaRepository<Profile, Long> {}
