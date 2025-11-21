package com.acme.learning.center.platform.profiles.domain.model.valueobjects;

import jakarta.persistence.Embeddable;
import jakarta.validation.constraints.Email;
@Embeddable
public record EmailAddress(@Email String address) {

    public EmailAddress() {
        this(null);
    }
}
