package com.acme.learning.center.platform.learning.domain.model.valueobjects;

import jakarta.persistence.Embeddable;

/**
 * StudentPerformanceMetricSet
 * @param totalCompletedCourses  the total number of completed courses by the student
 * @param totalCompletedTutorials the total number of completed tutorials by the student
 */
@Embeddable
public record StudentPerformanceMetricSet(Integer totalCompletedCourses,
                                          Integer totalCompletedTutorials) {
    public StudentPerformanceMetricSet {
        if (totalCompletedCourses < 0) {
        throw new IllegalArgumentException("Total completed courses cannot be negative");
        }
        if (totalCompletedTutorials < 0) {
        throw new IllegalArgumentException("Total completed tutorials cannot be negative");
        }
    }

    public StudentPerformanceMetricSet(){
        this(0, 0);
    }

    public  StudentPerformanceMetricSet incrementCompletedCourses() {
        return new StudentPerformanceMetricSet(this.totalCompletedCourses + 1,
                this.totalCompletedTutorials);
    }

    public StudentPerformanceMetricSet incrementCompletedTutorials() {
        return new StudentPerformanceMetricSet(this.totalCompletedCourses,
                this.totalCompletedTutorials + 1);
    }
}

