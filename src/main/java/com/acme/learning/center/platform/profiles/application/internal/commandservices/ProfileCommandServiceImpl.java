package com.acme.learning.center.platform.profiles.application.internal.commandservices;

import com.acme.learning.center.platform.profiles.domain.model.aggregates.Profile;
import com.acme.learning.center.platform.profiles.domain.model.commands.CreateProfileCommand;
import com.acme.learning.center.platform.profiles.domain.model.valueobjects.EmailAddress;
import com.acme.learning.center.platform.profiles.domain.services.ProfileCommandService;
import com.acme.learning.center.platform.profiles.infrastructure.persistence.jpa.repositories.ProfileRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ProfileCommandServiceImpl implements ProfileCommandService {
    private final ProfileRepository profileRepository;

    public ProfileCommandServiceImpl(ProfileRepository profileRepository) {
        this.profileRepository = profileRepository;
    }

    @Override
    public Optional<Profile> handle(CreateProfileCommand command) {
        var emailAddress = new EmailAddress(command.email());
        if (profileRepository.existsByEmailAddress(emailAddress)) {
            throw new IllegalArgumentException("Profile with email %s already exists");
        }
        var profile = new Profile(command);
        profileRepository.save(profile);
        return Optional.of(profile);
    }
}
