package com.acme.learning.center.platform.learning.interfaces.transform;

import com.acme.learning.center.platform.learning.domain.model.commands.UpdateCourseCommand;
import com.acme.learning.center.platform.learning.interfaces.resources.UpdateCourseResource;

public class UpdateCourseCommandFromResourceAssembler {
    public static UpdateCourseCommand toCommandFromResource(Long courseId,
                                                            UpdateCourseResource resource) {
        return  new UpdateCourseCommand(courseId, resource.title(),
                resource.description());
    }
}
