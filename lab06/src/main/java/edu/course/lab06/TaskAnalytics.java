package edu.course.lab06;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class TaskAnalytics {
    public Map<TaskStatus, Integer> countByStatus(List<ProjectTask> tasks) {
        Map<TaskStatus, Integer> counts = new HashMap<>();
        for (ProjectTask task : tasks) {
            TaskStatus status = task.getStatus();
            int count = counts.getOrDefault(status, 0);
            counts.put(status, count + 1);
        }
        return counts;
    }

    public Set<String> uniqueCategories(List<ProjectTask> tasks) {
        Set<String> categories = new HashSet<>();
        for (ProjectTask task : tasks) {
            categories.add(task.getCategory());
        }
        return categories;
    }

    public List<ProjectTask> sortTasks(List<ProjectTask> tasks) {
        List<ProjectTask> sorted = new ArrayList<>(tasks);
        Comparator<ProjectTask> byHoursAndId = (first, second) -> {
            int byHours = Integer.compare(first.getEstimatedHours(), second.getEstimatedHours());
            if (byHours != 0) {
                return byHours;
            }
            return first.getId().compareTo(second.getId());
        };
        sorted.sort(byHoursAndId);
        return sorted;
    }
}
