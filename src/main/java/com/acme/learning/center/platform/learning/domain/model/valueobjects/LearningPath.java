package com.acme.learning.center.platform.learning.domain.model.valueobjects;

import com.acme.learning.center.platform.learning.domain.model.aggregates.Course;
import com.acme.learning.center.platform.learning.domain.model.entities.LearningPathItem;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Embeddable;
import jakarta.persistence.OneToMany;

import java.util.List;
import java.util.Objects;
import java.util.function.Predicate;

@Embeddable
public class LearningPath {
    @OneToMany(mappedBy = "course", cascade = CascadeType.ALL)
    private List<LearningPathItem> learningPathItems;

    public LearningPath() {
        this.learningPathItems = List.of();
    }

    private LearningPathItem getLearningPathItemWithId(Long itemId) {
        return this.getFirstLearningPathItemWhere(item -> item.getId().equals(itemId));
    }

    /**
     * Get the first LearningPathItem that matches the given predicate.
     * @param predicate the predicate to filter LearningPathItems
     * @return the first matching LearningPathItem, or null if none found
     */
    private LearningPathItem getFirstLearningPathItemWhere(Predicate<LearningPathItem> predicate) {
        return learningPathItems.stream()
                .filter(predicate).findFirst().orElse(null);
    }

    /**
     * Get the learning path item with the given path item
     * @param tutorialId The tutorial id of the learning path item
     * @return The learning path item with the given tutorial id
     */
    public LearningPathItem getLearningPathItemWithTutorialId(TutorialId tutorialId) {
        return this.getFirstLearningPathItemWhere(item -> item.getTutorialId().equals(tutorialId));
    }

    /**
     * Get the next tutorial in the learning path
     * @param  currentTutorialId the id of the current tutorial
     * @return The id of the next tutorial in the learning path
     */
    public TutorialId getNextTutorialInLearningPath(TutorialId currentTutorialId) {
        LearningPathItem nextItem = getLearningPathItemWithTutorialId(currentTutorialId).getNextItem();
        return !Objects.isNull(nextItem) ? nextItem.getTutorialId() : null;
    }

    /**
     * Check if the given tutorial is the last tutorial in the learning path
     * @param currentTutorialId The id of the current tutorial
     * @return True if the given tutorial is the last tutorial in the learning path, false otherwise
     */
    public boolean isLastTutorialInLearningPath(TutorialId currentTutorialId) {
        return Objects.isNull(getNextTutorialInLearningPath(currentTutorialId));
    }

    /**
     * Get the first tutorial in the learning path
     */
    public TutorialId getFirstTutorialInLearningPath() {
        return learningPathItems.getFirst().getTutorialId();
    }

    /**
     * Get the last Learning Path Item
     */
    public LearningPathItem getLastItemInLearningPath() {
        return this.getFirstLearningPathItemWhere(item -> Objects.isNull(item.getNextItem()));
    }

    public boolean isEmpty() {
        return learningPathItems.isEmpty();
    }

    /**
     * Section Add a new item
     * Add a new item to the learning path
     */
    public void addItem(Course course, TutorialId tutorialId, LearningPathItem nextItem) {
        // Add the new item to the learning path before the next item
        LearningPathItem learningPathItem = new LearningPathItem(course, nextItem, tutorialId);
        learningPathItems.add(learningPathItem);
    }

    public void addItem(Course course, TutorialId tutorialId) {
        // Add the new item to the end of the learning path
        LearningPathItem learningPathItem = new LearningPathItem(course, null, tutorialId);
        LearningPathItem originalLastItem = null;
        if (!isEmpty()) originalLastItem = getLastItemInLearningPath();
        learningPathItems.add(learningPathItem);
        if (!Objects.isNull(originalLastItem)) originalLastItem.updateNextItem(learningPathItem);
    }

    public void addItem(Course course, TutorialId tutorialId, TutorialId nextTutorialId) {
        // Add the new item to the learning path before the next item
        LearningPathItem nextItem = getLearningPathItemWithTutorialId(nextTutorialId);
        addItem(course, tutorialId, nextItem);
    }






}
