package edu.course.lab04;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class IssueIdTest {
    @Test
    void equalKeys() {
        IssueId first = new IssueId("JAVA", 1);
        IssueId second = new IssueId("JAVA", 1);
        IssueId third = new IssueId("JAVA", 1);
        assertNotSame(first, second);
        assertTrue(first.equals(first));
        assertEquals(first, second);
        assertEquals(second, first);
        assertEquals(second, third);
        assertEquals(first, third);
        assertEquals(first.hashCode(), second.hashCode());
        assertEquals(first.hashCode(), first.hashCode());
    }

    @Test
    void differentKeys() {
        IssueId id = new IssueId("JAVA", 1);
        assertNotEquals(id, new IssueId("WEB", 1));
        assertNotEquals(id, new IssueId("JAVA", 2));
    }

    @Test
    void compareWithNullAndOtherType() {
        IssueId id = new IssueId("JAVA", 1);
        assertFalse(id.equals(null));
        assertFalse(id.equals("JAVA-1"));
    }

    @Test
    void createValidId() {
        IssueId id = new IssueId("JAVA", 1);
        assertEquals("JAVA", id.getProjectCode());
        assertEquals(1, id.getNumber());
    }

    @Test
    void createInvalidId() {
        assertThrows(IllegalArgumentException.class, () -> new IssueId(null, 1));
        assertThrows(IllegalArgumentException.class, () -> new IssueId(" ", 1));
        assertThrows(IllegalArgumentException.class, () -> new IssueId("JAVA", 0));
        assertThrows(IllegalArgumentException.class, () -> new IssueId("JAVA", -1));
    }
}
