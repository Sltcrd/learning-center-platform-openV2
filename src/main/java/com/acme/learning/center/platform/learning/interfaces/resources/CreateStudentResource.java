package com.acme.learning.center.platform.learning.interfaces.resources;

public record CreateStudentResource(
        String firstName,
        String lastName,
        String email,
        String street,
        String number,
        String city,
        String postalCode,
        String country
) {
    public CreateStudentResource {
        if (firstName == null || firstName.isBlank()) {
            throw new IllegalArgumentException("First name must not be null or blank");
        }
        if (lastName == null || lastName.isBlank()) {
            throw new IllegalArgumentException("Last name must not be null or blank");
        }
        if (email == null || email.isBlank() || !email.contains("@")) {
            throw new IllegalArgumentException("Email must be a valid email address");
        }
        if (street == null || street.isBlank()) {
            throw new IllegalArgumentException("Street must not be null or blank");
        }
        if (number == null || number.isBlank())
            throw new IllegalArgumentException("Number must not be null or blank");
        if (city == null || city.isBlank())
            throw new IllegalArgumentException("City must not be null or blank");
        if (postalCode == null || postalCode.isBlank())
            throw new IllegalArgumentException("Postal Code must not be null or blank");
        if (country == null || country.isBlank())
            throw new IllegalArgumentException("Country must not be null or blank");
    }
}
