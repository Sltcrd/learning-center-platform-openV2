package com.acme.learning.center.platform.profiles.application.acl;

import com.acme.learning.center.platform.profiles.domain.model.commands.CreateProfileCommand;
import com.acme.learning.center.platform.profiles.domain.model.queries.GetProfileByEmailQuery;
import com.acme.learning.center.platform.profiles.domain.model.valueobjects.EmailAddress;
import com.acme.learning.center.platform.profiles.domain.services.ProfileCommandService;
import com.acme.learning.center.platform.profiles.domain.services.ProfileQueryService;
import com.acme.learning.center.platform.profiles.interfaces.acl.ProfilesContextFacade;
import org.springframework.stereotype.Service;

@Service
public class ProfilesContextFacadeImpl implements ProfilesContextFacade {
    private final ProfileCommandService profileCommandService;
    private final ProfileQueryService profileQueryService;

    public ProfilesContextFacadeImpl(ProfileCommandService profileCommandService, ProfileQueryService profileQueryService) {
        this.profileCommandService = profileCommandService;
        this.profileQueryService = profileQueryService;
    }

    @Override
    public Long fetchProfileIdByEmail(String email) {
        var profile = profileQueryService.handle(new GetProfileByEmailQuery(
                new EmailAddress(email)
        ));
        return profile.isEmpty() ? Long.valueOf(0L) : profile.get().getId();
    }

    @Override
    public Long createProfile(String firstName, String lastName, String email,
                              String street, String number, String city,
                              String postalCode, String country) {
        var createProfileCommand = new CreateProfileCommand(
                firstName, lastName, email, street,
                number, city, postalCode, country);
        var profile = profileCommandService.handle(createProfileCommand);
        return profile.isEmpty() ? Long.valueOf(0L) : profile.get().getId();

    }
}
