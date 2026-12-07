package edu.course.lab06;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class TaskAnalyticsTest {
    private final TaskAnalytics analytics = new TaskAnalytics();

    @Test
    void countsTasksByStatus() {
        List<ProjectTask> tasks = List.of(
                new ProjectTask("T-1", "Отчёт", "backend", 3, TaskStatus.READY),
                new ProjectTask("T-2", "Тесты", "backend", 2, TaskStatus.DONE),
                new ProjectTask("T-3", "Меню", "frontend", 3, TaskStatus.READY));

        Map<TaskStatus, Integer> counts = analytics.countByStatus(tasks);

        assertEquals(Map.of(TaskStatus.READY, 2, TaskStatus.DONE, 1), counts);
    }

    @Test
    void returnsUniqueCategories() {
        List<ProjectTask> tasks = List.of(
                new ProjectTask("T-1", "Отчёт", "backend", 3, TaskStatus.READY),
                new ProjectTask("T-2", "Тесты", "backend", 2, TaskStatus.DONE),
                new ProjectTask("T-3", "Меню", "frontend", 3, TaskStatus.READY));

        assertEquals(Set.of("backend", "frontend"), analytics.uniqueCategories(tasks));
    }

    @Test
    void sortsCopyByHoursThenId() {
        ProjectTask first = new ProjectTask("T-1", "Отчёт", "backend", 5, TaskStatus.READY);
        ProjectTask second = new ProjectTask("T-2", "Тесты", "backend", 2, TaskStatus.DONE);
        ProjectTask third = new ProjectTask("T-3", "Меню", "frontend", 2, TaskStatus.READY);
        List<ProjectTask> original = new ArrayList<>(List.of(first, third, second));

        List<ProjectTask> sorted = analytics.sortTasks(original);

        assertNotSame(original, sorted);
        assertEquals(List.of(second, third, first), sorted);
        assertEquals(List.of(first, third, second), original);
    }

    @Test
    void handlesEmptyList() {
        List<ProjectTask> tasks = List.of();

        assertTrue(analytics.countByStatus(tasks).isEmpty());
        assertTrue(analytics.uniqueCategories(tasks).isEmpty());
        assertTrue(analytics.sortTasks(tasks).isEmpty());
    }
}
