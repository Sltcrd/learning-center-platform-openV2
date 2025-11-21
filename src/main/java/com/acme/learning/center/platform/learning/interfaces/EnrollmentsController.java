package com.acme.learning.center.platform.learning.interfaces;

import com.acme.learning.center.platform.learning.domain.model.commands.CancelEnrollmentCommand;
import com.acme.learning.center.platform.learning.domain.model.commands.ConfirmEnrollmentCommand;
import com.acme.learning.center.platform.learning.domain.model.commands.RejectEnrollmentCommand;
import com.acme.learning.center.platform.learning.domain.model.queries.GetAllEnrollmentsQuery;
import com.acme.learning.center.platform.learning.domain.model.queries.GetEnrollmentByAcmeStudentRecordIdAndCourseIdQuery;
import com.acme.learning.center.platform.learning.domain.services.EnrollmentCommandService;
import com.acme.learning.center.platform.learning.domain.services.EnrollmentQueryService;
import com.acme.learning.center.platform.learning.interfaces.resources.EnrollmentResource;
import com.acme.learning.center.platform.learning.interfaces.resources.RequestEnrollmentResource;
import com.acme.learning.center.platform.learning.interfaces.transform.EnrollmentResourceFromEntityAssembler;
import com.acme.learning.center.platform.learning.interfaces.transform.RequestEnrollmentCommandFromResourceAssembler;
import com.acme.learning.center.platform.shared.interfaces.rest.resources.MessageResource;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.w3c.dom.stylesheets.LinkStyle;

import java.util.List;

import static org.springframework.http.MediaType.APPLICATION_JSON_VALUE;

@RestController
@RequestMapping(value = "/api/v1/enrollments", produces = APPLICATION_JSON_VALUE)
@Tag(name = "Enrollments", description = "Available Enrollment Endpoitns")
public class EnrollmentsController {
    private final EnrollmentCommandService enrollmentCommandService;
    private final EnrollmentQueryService enrollmentQueryService;

    public EnrollmentsController(EnrollmentCommandService enrollmentCommandService, EnrollmentQueryService enrollmentQueryService) {
        this.enrollmentCommandService = enrollmentCommandService;
        this.enrollmentQueryService = enrollmentQueryService;
    }

    @PostMapping()
    @Operation(summary = "Request Enrollment")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Enrollment requested successfully"),
            @ApiResponse(responseCode = "400", description = "Bad Request"),
            @ApiResponse(responseCode = "404", description = "Enrollment not found")
    })
    public ResponseEntity<EnrollmentResource> requestEnrollment(@RequestBody RequestEnrollmentResource resource) {
        var enrollmentId = enrollmentCommandService.handle(
                RequestEnrollmentCommandFromResourceAssembler.toCommandFromResource(resource));
        if (enrollmentId == null || enrollmentId.equals(0L)) return ResponseEntity.badRequest().build();
        var enrollment = enrollmentQueryService.handle(
                new GetEnrollmentByAcmeStudentRecordIdAndCourseIdQuery(
                        RequestEnrollmentCommandFromResourceAssembler.toCommandFromResource(resource).studentRecordId(),
                        RequestEnrollmentCommandFromResourceAssembler.toCommandFromResource(resource).courseId()
                )
        );
        if (enrollment.isEmpty()) return ResponseEntity.notFound().build();
        var enrollmentResource = EnrollmentResourceFromEntityAssembler.toResourceFromEntity(enrollment.get());
        return ResponseEntity.ok(enrollmentResource);
    }


    @PostMapping("/{enrollmentId}/confirmations")
    @Operation(summary = "Confirm Enrollment")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Enrollment confirmed successfully"),
            @ApiResponse(responseCode = "400", description = "Bad Request")
    })
    public ResponseEntity<MessageResource> confirmEnrollment(@PathVariable Long enrollmentId) {
        var confirmedEnrollment = enrollmentCommandService.handle(new ConfirmEnrollmentCommand(enrollmentId));
        if (confirmedEnrollment == null || confirmedEnrollment.equals(0L))
            return ResponseEntity.badRequest().build();
        return ResponseEntity.ok(new MessageResource("Enrollment confirmed successfully"));
    }

    @PostMapping("/{enrollmentId}/rejections")
    @Operation(summary = "Reject Enrollment")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Enrollment rejected successfully"),
            @ApiResponse(responseCode = "400", description = "Bad Request")
    })
    public ResponseEntity<MessageResource> rejectEnrollment(@PathVariable Long enrollmentId) {
        enrollmentCommandService.handle(new RejectEnrollmentCommand(enrollmentId));
        return ResponseEntity.ok(new MessageResource("Rejected Enrollment ID: " + enrollmentId));
    }

    @PostMapping("/{enrollmentId}/cancellations")
    @Operation(summary = "Cancel Enrollment")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Enrollment cancelled successfully"),
            @ApiResponse(responseCode = "400", description = "Bad Request")
    })
    public ResponseEntity<MessageResource> cancelEnrollment(@PathVariable Long enrollmentId) {
        enrollmentCommandService.handle(new CancelEnrollmentCommand(enrollmentId));
        return ResponseEntity.ok(new MessageResource("Cancelled Enrollment ID: " + enrollmentId));
    }

    @GetMapping
    @Operation(summary = "Get all enrollments")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Enrollments found")
    })
    public ResponseEntity<List<EnrollmentResource>> getAllEnrollments() {
        var enrollments = enrollmentQueryService.handle(new GetAllEnrollmentsQuery());
        var enrollmentResources = enrollments.stream().map(
                EnrollmentResourceFromEntityAssembler::toResourceFromEntity).toList();
        return ResponseEntity.ok(enrollmentResources);
    }

}
