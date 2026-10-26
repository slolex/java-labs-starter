package edu.course.lab03;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class EffortPriorityPolicyTest {

    @Test
    void priorityEqualsEstimatedHours() {
        PriorityPolicy policy = new EffortPriorityPolicy();
        ProjectTask task = new ProjectTask("T-1", "Отчёт", TaskStatus.TODO, 8);

        assertEquals(8, policy.calculatePriority(task));
    }

    @Test
    void biggerTaskHasHigherPriority() {
        PriorityPolicy policy = new EffortPriorityPolicy();
        ProjectTask small = new ProjectTask("T-1", "Опечатка", TaskStatus.TODO, 1);
        ProjectTask big = new ProjectTask("T-2", "Модуль оплаты", TaskStatus.TODO, 40);

        assertTrue(policy.calculatePriority(big) > policy.calculatePriority(small));
    }
}