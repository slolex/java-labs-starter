package edu.course.lab04;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class IssueRegistryTest {
    @Test
    void emptyRegistry() {
        IssueRegistry registry = new IssueRegistry();
        IssueId id = new IssueId("JAVA", 1);
        assertEquals(0, registry.size());
        assertFalse(registry.containsKey(id));
        assertNull(registry.get(id));
        assertNull(registry.remove(id));
    }

    @Test
    void findByEqualKey() {
        IssueRegistry registry = new IssueRegistry();
        IssueId first = new IssueId("JAVA", 1);
        IssueId second = new IssueId("JAVA", 1);
        ProjectTask task = new ProjectTask("T-1", "Отчет", 5);
        registry.put(first, task);
        assertNotSame(first, second);
        assertSame(task, registry.get(second));
        assertTrue(registry.containsKey(second));
        assertEquals(1, registry.size());
    }

    @Test
    void replaceByEqualKey() {
        IssueRegistry registry = new IssueRegistry();
        IssueId first = new IssueId("JAVA", 1);
        IssueId second = new IssueId("JAVA", 1);
        ProjectTask oldTask = new ProjectTask("T-1", "Отчет", 5);
        ProjectTask newTask = new ProjectTask("T-2", "Тесты", 3);
        registry.put(first, oldTask);
        registry.put(second, newTask);
        assertSame(newTask, registry.get(first));
        assertEquals(1, registry.size());
    }

    @Test
    void differentKeysWithSameHashCode() {
        IssueRegistry registry = new IssueRegistry();
        IssueId first = new IssueId("Aa", 1);
        IssueId second = new IssueId("BB", 1);
        ProjectTask firstTask = new ProjectTask("T-1", "Отчет", 5);
        ProjectTask secondTask = new ProjectTask("T-2", "Тесты", 3);
        assertNotEquals(first, second);
        assertEquals(first.hashCode(), second.hashCode());
        registry.put(first, firstTask);
        registry.put(second, secondTask);
        assertEquals(2, registry.size());
        assertSame(firstTask, registry.get(new IssueId("Aa", 1)));
        assertSame(secondTask, registry.get(new IssueId("BB", 1)));
        assertSame(firstTask, registry.remove(new IssueId("Aa", 1)));
        assertSame(secondTask, registry.get(second));
        assertEquals(1, registry.size());
    }

    @Test
    void removeByEqualKey() {
        IssueRegistry registry = new IssueRegistry();
        IssueId id = new IssueId("JAVA", 1);
        ProjectTask task = new ProjectTask("T-1", "Отчет", 5);
        registry.put(id, task);
        assertSame(task, registry.remove(new IssueId("JAVA", 1)));
        assertFalse(registry.containsKey(id));
        assertNull(registry.get(id));
        assertEquals(0, registry.size());
    }
}
