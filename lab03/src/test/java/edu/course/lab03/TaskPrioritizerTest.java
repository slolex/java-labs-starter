package edu.course.lab03;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class TaskPrioritizerTest {

    private final ProjectTask bigTask = new ProjectTask("T-1", "Модуль оплаты", TaskStatus.TODO, 40);

    private final ProjectTask smallTask = new ProjectTask("T-2", "Исправить вход", TaskStatus.IN_PROGRESS, 2);

    @Test
    void effortPolicyChoosesBiggerTask() {
        TaskPrioritizer prioritizer = new TaskPrioritizer(new EffortPriorityPolicy());

        ProjectTask result = prioritizer.choose(bigTask, smallTask);

        assertEquals("T-1", result.getId());
    }

    @Test
    void statusPolicyChoosesTaskInProgress() {
        TaskPrioritizer prioritizer = new TaskPrioritizer(new StatusPriorityPolicy());

        ProjectTask result = prioritizer.choose(bigTask, smallTask);

        assertEquals("T-2", result.getId());
    }

    @Test
    void replacingPolicyChangesResult() {
        TaskPrioritizer byEffort = new TaskPrioritizer(new EffortPriorityPolicy());
        TaskPrioritizer byStatus = new TaskPrioritizer(new StatusPriorityPolicy());
        TaskPrioritizer byShortTask = new TaskPrioritizer(new ShortTaskPriorityPolicy());

        assertEquals("T-1", byEffort.choose(bigTask, smallTask).getId());
        assertEquals("T-2", byStatus.choose(bigTask, smallTask).getId());
        assertEquals("T-2", byShortTask.choose(bigTask, smallTask).getId());
    }

    @Test
    void returnsFirstTaskWhenPrioritiesAreEqual() {
        ProjectTask a = new ProjectTask("A", "Задача A", TaskStatus.TODO, 5);
        ProjectTask b = new ProjectTask("B", "Задача B", TaskStatus.TODO, 5);
        TaskPrioritizer prioritizer = new TaskPrioritizer(new EffortPriorityPolicy());

        assertEquals("A", prioritizer.choose(a, b).getId());
    }

    @Test
    void doesNotChangeTasks() {
        TaskPrioritizer prioritizer = new TaskPrioritizer(new StatusPriorityPolicy());

        prioritizer.choose(bigTask, smallTask);

        assertEquals(TaskStatus.TODO, bigTask.getStatus());
        assertEquals(40, bigTask.getEstimatedHours());
        assertEquals(TaskStatus.IN_PROGRESS, smallTask.getStatus());
        assertEquals(2, smallTask.getEstimatedHours());
    }

    @Test
    void throwsForNullPolicy() {
        assertThrows(IllegalArgumentException.class, () -> new TaskPrioritizer(null));
    }
}
