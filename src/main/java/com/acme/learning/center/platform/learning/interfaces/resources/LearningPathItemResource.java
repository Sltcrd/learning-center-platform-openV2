package com.acme.learning.center.platform.learning.interfaces.resources;

public record LearningPathItemResource(Long learningPathItemId,
                                       Long courseId,
                                       Long tutorialId) {
}
