package com.acme.learning.center.platform.learning.domain.model.queries;

import com.acme.learning.center.platform.learning.domain.model.valueobjects.TutorialId;

public record GetLearningPathItemByCourseIdAndTutorialIdQuery(
        Long courseId, TutorialId tutorialId) {
    public GetLearningPathItemByCourseIdAndTutorialIdQuery {
        if (courseId == null || courseId <= 0) {
            throw new IllegalArgumentException("courseId must be a " +
                    "positive non-null value");
        }
        if (tutorialId == null ||
        tutorialId.tutorialId() <= 0) {
            throw new IllegalArgumentException("tutorialId must " +
                    "be a non-null value");
        }
    }
}
