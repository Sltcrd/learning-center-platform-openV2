package com.acme.learning.center.platform.learning.domain.model.commands;

import com.acme.learning.center.platform.learning.domain.model.valueobjects.TutorialId;

public record AddTutorialToCourseLearningPathCommand(TutorialId tutorialId, Long courseId) {

    public AddTutorialToCourseLearningPathCommand {
        if (tutorialId == null || tutorialId.tutorialId() <= 0) {
            throw new IllegalArgumentException("tutorialId cannot be null or less than 1");
        }
        if (courseId == null || courseId <= 0) {
            throw new IllegalArgumentException("courseId cannot be null or less than 1");
        }
    }
}
