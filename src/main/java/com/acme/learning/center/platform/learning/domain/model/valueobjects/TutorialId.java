package com.acme.learning.center.platform.learning.domain.model.valueobjects;

import jakarta.persistence.Embeddable;

/**
 * Value object representing the unique identifier of a Tutorial.
 * @param tutorialId the unique identifier of the tutorial
 */
@Embeddable
public record TutorialId(Long tutorialId) {
    public TutorialId {
        if (tutorialId == null || tutorialId < 0) {
            throw new IllegalArgumentException("TutorialId must be a" +
                    " positive non-null value.");
        }
    }
}
