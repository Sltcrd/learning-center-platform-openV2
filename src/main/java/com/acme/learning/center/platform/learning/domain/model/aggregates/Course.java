package com.acme.learning.center.platform.learning.domain.model.aggregates;

import com.acme.learning.center.platform.learning.domain.model.commands.CreateCourseCommand;
import com.acme.learning.center.platform.learning.domain.model.valueobjects.LearningPath;
import com.acme.learning.center.platform.learning.domain.model.valueobjects.TutorialId;
import com.acme.learning.center.platform.shared.domain.model.aggregates.AuditableAbstractAggregateRoot;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import lombok.Getter;

@Entity
@Getter
public class Course extends AuditableAbstractAggregateRoot<Course> {

    private String title;
    private String description;

    @Embedded
    private final LearningPath learningPath;

    public Course() {
        this.title = "";
        this.description = "";
        learningPath = new LearningPath();
    }

    public Course(CreateCourseCommand command) {
        this.title = command.title();
        this.description = command.description();
        learningPath = new LearningPath();
    }

    public Course updateInformation(String title, String description) {
        this.title = title;
        this.description = description;
        return this;
    }

    /**
     * Add a tutorial to the learning path
     */
    public void addTutorialToLearningPath(TutorialId tutorialId) {
        this.learningPath.addItem(this, tutorialId);
    }

    /**
     * Add a tutorial to the learning path with next tutorial
     */
    public void addTutorialToLearningPath(TutorialId tutorialId, TutorialId nextTutorialId) {
        this.learningPath.addItem(this, tutorialId, nextTutorialId);
    }


}
