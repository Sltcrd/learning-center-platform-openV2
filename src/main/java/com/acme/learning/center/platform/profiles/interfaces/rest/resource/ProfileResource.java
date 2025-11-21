package com.acme.learning.center.platform.profiles.interfaces.rest.resource;

public record ProfileResource(
        Long id,
        String fullName,
        String email,
        String streetAddress
) {
}
