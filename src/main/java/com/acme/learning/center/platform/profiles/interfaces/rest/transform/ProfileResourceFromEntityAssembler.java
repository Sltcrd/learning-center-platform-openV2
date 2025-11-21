package com.acme.learning.center.platform.profiles.interfaces.rest.transform;

import com.acme.learning.center.platform.profiles.domain.model.aggregates.Profile;
import com.acme.learning.center.platform.profiles.interfaces.rest.resource.CreateProfileResource;
import com.acme.learning.center.platform.profiles.interfaces.rest.resource.ProfileResource;

public class ProfileResourceFromEntityAssembler {
    public static ProfileResource toResourceFromEntity(Profile entity) {
        return new ProfileResource(
                entity.getId(),
                entity.getFullName(),
                entity.getEmailAddress(),
                entity.getStreetAddress()
        );
    }
}
