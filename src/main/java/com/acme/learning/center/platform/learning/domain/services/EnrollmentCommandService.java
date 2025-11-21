package com.acme.learning.center.platform.learning.domain.services;

import com.acme.learning.center.platform.learning.domain.model.commands.*;

/**
 * Service interface for handling enrollment-related commands.
 */
public interface EnrollmentCommandService {
    Long handle(RequestEnrollmentCommand command);
    Long handle(ConfirmEnrollmentCommand command);
    Long handle(RejectEnrollmentCommand command);
    Long handle(CancelEnrollmentCommand command);
    Long handle(CompleteTutorialForEnrollmentCommand command);
}
