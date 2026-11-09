package edu.course.lab04;

import java.util.HashMap;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MutableIssueIdTest {
    @Test
    void changingKeyBreaksSearch() {
        HashMap<MutableIssueId, ProjectTask> tasks = new HashMap<>();
        MutableIssueId id = new MutableIssueId("JAVA", 1);
        ProjectTask task = new ProjectTask("T-1", "Отчет", 5);
        tasks.put(id, task);
        assertSame(task, tasks.get(id));
        id.setNumber(2);
        assertNull(tasks.get(id));
        assertNull(tasks.get(new MutableIssueId("JAVA", 1)));
        assertNull(tasks.get(new MutableIssueId("JAVA", 2)));
        assertEquals(1, tasks.size());
        id.setNumber(1);
        assertSame(task, tasks.get(id));
    }
}
