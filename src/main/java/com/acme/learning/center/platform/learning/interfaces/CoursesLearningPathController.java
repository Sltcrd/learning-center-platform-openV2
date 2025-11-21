package com.acme.learning.center.platform.learning.interfaces;

import com.acme.learning.center.platform.learning.domain.model.commands.AddTutorialToCourseLearningPathCommand;
import com.acme.learning.center.platform.learning.domain.model.commands.DeleteCourseCommand;
import com.acme.learning.center.platform.learning.domain.model.queries.GetAllCoursesQuery;
import com.acme.learning.center.platform.learning.domain.model.queries.GetCourseByIdQuery;
import com.acme.learning.center.platform.learning.domain.model.queries.GetLearningPathItemByCourseIdAndTutorialIdQuery;
import com.acme.learning.center.platform.learning.domain.model.valueobjects.TutorialId;
import com.acme.learning.center.platform.learning.domain.services.CourseCommandService;
import com.acme.learning.center.platform.learning.domain.services.CourseQueryService;
import com.acme.learning.center.platform.learning.interfaces.resources.CourseResource;
import com.acme.learning.center.platform.learning.interfaces.resources.CreateCourseResource;
import com.acme.learning.center.platform.learning.interfaces.resources.LearningPathItemResource;
import com.acme.learning.center.platform.learning.interfaces.resources.UpdateCourseResource;
import com.acme.learning.center.platform.learning.interfaces.transform.CourseResourceFromEntityAssembler;
import com.acme.learning.center.platform.learning.interfaces.transform.CreateCourseCommandFromResourceAssembler;
import com.acme.learning.center.platform.learning.interfaces.transform.LearningPathItemResourceFromEntityAssembler;
import com.acme.learning.center.platform.learning.interfaces.transform.UpdateCourseCommandFromResourceAssembler;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static org.springframework.http.MediaType.APPLICATION_JSON_VALUE;

@RestController
@RequestMapping(value = "/api/v1/courses/{courseId}/learning-paht-items", produces = APPLICATION_JSON_VALUE)
@Tag(name =  "Courses")
public class CoursesLearningPathController {
    private final CourseCommandService courseCommandService;
    private final CourseQueryService courseQueryService;

    public CoursesLearningPathController(CourseCommandService courseCommandService, CourseQueryService courseQueryService) {
        this.courseCommandService = courseCommandService;
        this.courseQueryService = courseQueryService;
    }

    @PostMapping("/{tutorialId}")
    @Operation(summary = "Add a tutorial to the learning path of a course")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Tutorial added to the learning path of the course"),
            @ApiResponse(responseCode = "404", description = "Course or tutorial not found")
    })
    public ResponseEntity<LearningPathItemResource> addTutorialToCourseLearningPath(
            @PathVariable Long courseId, @PathVariable Long tutorialId) {
        courseCommandService.handle(new AddTutorialToCourseLearningPathCommand(new TutorialId(tutorialId), courseId));
        var learningPathItem = courseQueryService.handle(
                new GetLearningPathItemByCourseIdAndTutorialIdQuery(courseId, new TutorialId(tutorialId)));
        if (learningPathItem.isEmpty()) return  ResponseEntity.notFound().build();
        var learningPathItemResource = LearningPathItemResourceFromEntityAssembler.toResourceFromEntity(
                learningPathItem.get());
        return new ResponseEntity<>(learningPathItemResource, HttpStatus.CREATED);
    }
}