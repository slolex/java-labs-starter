package edu.course.lab03;

public class ShortTaskPriorityPolicy implements PriorityPolicy {

    @Override
    public int calculatePriority(ProjectTask task) {
        return 1000 - task.getEstimatedHours();
    }
}