package com.acme.learning.center.platform.learning.interfaces.transform;

import com.acme.learning.center.platform.learning.domain.model.entities.LearningPathItem;
import com.acme.learning.center.platform.learning.interfaces.resources.LearningPathItemResource;

public class LearningPathItemResourceFromEntityAssembler {
    public static LearningPathItemResource toResourceFromEntity(LearningPathItem entity) {
        return  new LearningPathItemResource(entity.getId(),
                entity.getCourse().getId(), entity.getTutorialId().tutorialId());
    }
}
