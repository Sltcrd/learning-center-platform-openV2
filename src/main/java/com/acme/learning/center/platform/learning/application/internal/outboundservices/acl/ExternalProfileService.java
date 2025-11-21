package com.acme.learning.center.platform.learning.application.internal.outboundservices.acl;

import com.acme.learning.center.platform.learning.domain.model.valueobjects.ProfileId;
import com.acme.learning.center.platform.profiles.interfaces.acl.ProfilesContextFacade;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ExternalProfileService {
    private final ProfilesContextFacade profilesContextFacade;

    public ExternalProfileService(ProfilesContextFacade profilesContextFacade) {
        this.profilesContextFacade = profilesContextFacade;
    }

    public Optional<ProfileId> fetchProfileByEmail(String email) {
        var profileId = profilesContextFacade.fetchProfileIdByEmail(email);
        return profileId == 0L ? Optional.empty() : Optional.of(new ProfileId(profileId));
    }

    public Optional<ProfileId> createProfile(String firsName, String lastName, String email,
                                             String street, String number, String city,
                                             String postalCode, String country) {
        var profileId = profilesContextFacade.createProfile(firsName, lastName, email, street,
                number, city, postalCode, country);
        return profileId == 0L ? Optional.empty() : Optional.of(new ProfileId(profileId));
    }
}
