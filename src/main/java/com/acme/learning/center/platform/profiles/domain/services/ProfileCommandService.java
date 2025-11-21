package com.acme.learning.center.platform.profiles.domain.services;

import com.acme.learning.center.platform.profiles.domain.model.aggregates.Profile;
import com.acme.learning.center.platform.profiles.domain.model.commands.CreateProfileCommand;

import java.util.Optional;

public interface ProfileCommandService {

    Optional<Profile> handle(CreateProfileCommand command);
}
