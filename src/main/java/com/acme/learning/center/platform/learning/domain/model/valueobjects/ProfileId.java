package com.acme.learning.center.platform.learning.domain.model.valueobjects;

import jakarta.persistence.Embeddable;

/**
 * Value object representing a Profile Identifier.
 * @summary ProfileId is a value object that encapsulates the unique identifier
 * for a user profile within the learning center platform.
 * @param profileId the unique identifier for the profile
 */
@Embeddable
public record ProfileId(Long profileId) {
    public ProfileId {
        if (profileId == null || profileId <= 0) {
            throw new IllegalArgumentException("ProfileId must be a" +
                    " positive non-null value.");
        }
    }

}
