package com.acme.learning.center.platform.learning.infrastructure.persistence.jpa.repositories;

import com.acme.learning.center.platform.learning.domain.model.aggregates.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Repository interface for Course entity.
 */
@Repository
public interface CourseRepository extends JpaRepository<Course, Long> {
    /**
     * Find a course by its title.
     */
    Optional<Course> findByTitle(String title);

    /**
     * Check if a course exists by its title.
     */
    boolean existsByTitle(String title);

    /**
     * Check if a course exists by its title excluding a specific ID.
     */
    boolean existsByTitleAndIdIsNot(String title, Long id);
}
