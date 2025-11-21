package com.acme.learning.center.platform.learning.interfaces;

import com.acme.learning.center.platform.learning.domain.model.queries.ExistsByAcmeStudentRecordIdQuery;
import com.acme.learning.center.platform.learning.domain.model.queries.GetAllEnrollmentsByAcmeStudentRecordIdQuery;
import com.acme.learning.center.platform.learning.domain.model.valueobjects.AcmeStudentRecordId;
import com.acme.learning.center.platform.learning.domain.services.EnrollmentQueryService;
import com.acme.learning.center.platform.learning.domain.services.StudentQueryService;
import com.acme.learning.center.platform.learning.interfaces.resources.EnrollmentResource;
import com.acme.learning.center.platform.learning.interfaces.transform.EnrollmentResourceFromEntityAssembler;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static org.springframework.http.MediaType.APPLICATION_JSON_VALUE;

@RestController
@RequestMapping(value = "/api/v1/students/{studentRecordId}/enrollments", produces = APPLICATION_JSON_VALUE)
@Tag(name = "Students")
public class StudentEnrollmentsController {
    private final EnrollmentQueryService enrollmentQueryService;
    private final StudentQueryService studentQueryService;

    public StudentEnrollmentsController(EnrollmentQueryService enrollmentQueryService, StudentQueryService studentQueryService) {
        this.enrollmentQueryService = enrollmentQueryService;
        this.studentQueryService = studentQueryService;
    }

    @GetMapping
    @Operation(summary = "Get enrollments for a student")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Enrollments retrieve successfully"),
            @ApiResponse(responseCode = "404", description = "Student not found")
    })
    public ResponseEntity<List<EnrollmentResource>> getEnrollmentsForStudentWithStudentRecordId
            (@PathVariable String studentRecordId) {
        var acmeStudentRecordId = new AcmeStudentRecordId(studentRecordId);
        var existByAcmeStudentRecordIdQuery = new ExistsByAcmeStudentRecordIdQuery(acmeStudentRecordId);
        if (!studentQueryService.handle(existByAcmeStudentRecordIdQuery)) return ResponseEntity.notFound().build();
        var enrollments = enrollmentQueryService.handle(
                new GetAllEnrollmentsByAcmeStudentRecordIdQuery(acmeStudentRecordId));
        var enrollmentResources = enrollments.stream().map(
                EnrollmentResourceFromEntityAssembler:: toResourceFromEntity
        ).toList();
        return ResponseEntity.ok(enrollmentResources);
    }
}
