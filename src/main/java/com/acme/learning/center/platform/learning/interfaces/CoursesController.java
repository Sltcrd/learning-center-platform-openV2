package com.acme.learning.center.platform.learning.interfaces;

import com.acme.learning.center.platform.learning.domain.model.commands.DeleteCourseCommand;
import com.acme.learning.center.platform.learning.domain.model.queries.GetAllCoursesQuery;
import com.acme.learning.center.platform.learning.domain.model.queries.GetCourseByIdQuery;
import com.acme.learning.center.platform.learning.domain.services.CourseCommandService;
import com.acme.learning.center.platform.learning.domain.services.CourseQueryService;
import com.acme.learning.center.platform.learning.interfaces.resources.CourseResource;
import com.acme.learning.center.platform.learning.interfaces.resources.CreateCourseResource;
import com.acme.learning.center.platform.learning.interfaces.resources.UpdateCourseResource;
import com.acme.learning.center.platform.learning.interfaces.transform.CourseResourceFromEntityAssembler;
import com.acme.learning.center.platform.learning.interfaces.transform.CreateCourseCommandFromResourceAssembler;
import com.acme.learning.center.platform.learning.interfaces.transform.UpdateCourseCommandFromResourceAssembler;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static org.springframework.http.MediaType.APPLICATION_JSON_VALUE;

@RestController
@RequestMapping(value = "/api/v1/courses", produces = APPLICATION_JSON_VALUE)
public class CoursesController {
    private final CourseCommandService courseCommandService;
    private final CourseQueryService courseQueryService;

    public CoursesController(CourseCommandService courseCommandService, CourseQueryService courseQueryService) {
        this.courseCommandService = courseCommandService;
        this.courseQueryService = courseQueryService;
    }

    @PostMapping
    @Operation(summary = "Create a new course", description = "Create a new course")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "201", description = "Course created"),
            @ApiResponse(responseCode = "400", description = "Invalid input or Bad Request"),
            @ApiResponse(responseCode = "404", description = "Course not found")
    })
    public ResponseEntity<CourseResource> createCourse(@RequestBody CreateCourseResource resource) {
        var courseId = courseCommandService
                .handle(CreateCourseCommandFromResourceAssembler.toCommandFromResource(resource));
        if (courseId == null || courseId == 0L) return ResponseEntity.badRequest().build();
        var course = courseQueryService.handle(new GetCourseByIdQuery(courseId));
        if (course.isEmpty()) return ResponseEntity.notFound().build();
        var courseResource = CourseResourceFromEntityAssembler.toResourceFromEntity(course.get());
        return new ResponseEntity<>(courseResource, HttpStatus.CREATED);
    }

    @PutMapping("/{courseId}")
    @Operation(summary = "Update a course")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "200", description = "Course updated"),
            @ApiResponse(responseCode = "404", description = "Course not found")
    })
    public ResponseEntity<CourseResource> updateCourse(@PathVariable Long courseId,
                                                       @RequestBody UpdateCourseResource resource) {
        var updatedCourse = courseCommandService.handle(
                UpdateCourseCommandFromResourceAssembler.toCommandFromResource(courseId, resource));
        if (updatedCourse.isEmpty()) return ResponseEntity.notFound().build();
        var updatedCourseResource = CourseResourceFromEntityAssembler.toResourceFromEntity(updatedCourse.get());
        return ResponseEntity.ok(updatedCourseResource);
    }

    @DeleteMapping("/{courseId}")
    @Operation(summary = "Delete a course")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "200", description = "Course deleted"),
            @ApiResponse(responseCode = "404", description = "Course not found")
    })
    public ResponseEntity<?> deleteCourse(@PathVariable Long courseId) {
        courseCommandService.handle(new DeleteCourseCommand(courseId));
        return ResponseEntity.ok("Course with given id successfully deleted");
    }

    @GetMapping("/{courseId}")
    @Operation(summary = "Get course by id")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "200", description = "Course found"),
            @ApiResponse(responseCode = "404", description = "Course not found")
    })
    public ResponseEntity<CourseResource> getCourseById(@PathVariable Long courseId) {
        var course = courseQueryService.handle(new GetCourseByIdQuery(courseId));
        if (course.isEmpty()) return ResponseEntity.notFound().build();
        var courseResource = CourseResourceFromEntityAssembler.toResourceFromEntity(course.get());
        return ResponseEntity.ok(courseResource);
    }

    @GetMapping
    @Operation(summary = "Get all courses")
    @ApiResponses( value = {
            @ApiResponse(responseCode = "200", description = "Courses found"),
            @ApiResponse(responseCode = "404", description = "Courses not found")
    })
    public ResponseEntity<List<CourseResource>> getAllCourses() {
        var courses = courseQueryService.handle(new GetAllCoursesQuery());
        if (courses.isEmpty()) return ResponseEntity.notFound().build();
        var coursesResource = courses.stream()
                .map(CourseResourceFromEntityAssembler::toResourceFromEntity).toList();
        return ResponseEntity.ok(coursesResource);
    }
}
