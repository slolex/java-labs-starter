package edu.course.lab03;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class StatusPriorityPolicyTest {

    @Test
    void inProgressHasHighestPriority() {
        PriorityPolicy policy = new StatusPriorityPolicy();
        ProjectTask task = new ProjectTask("T-1", "Вход", TaskStatus.IN_PROGRESS, 5);

        assertEquals(2, policy.calculatePriority(task));
    }

    @Test
    void todoHasMiddlePriority() {
        PriorityPolicy policy = new StatusPriorityPolicy();
        ProjectTask task = new ProjectTask("T-2", "Отчёт", TaskStatus.TODO, 5);

        assertEquals(1, policy.calculatePriority(task));
    }

    @Test
    void doneHasZeroPriority() {
        PriorityPolicy policy = new StatusPriorityPolicy();
        ProjectTask task = new ProjectTask("T-3", "Логотип", TaskStatus.DONE, 5);

        assertEquals(0, policy.calculatePriority(task));
    }
}
