package edu.course.lab06;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class BoxTest {
    @Test
    void storesString() {
        Box<String> box = new Box<>("JAVA");
        assertEquals("JAVA", box.get());
        box.set("WEB");
        assertEquals("WEB", box.get());
        // box.set(10);
    }

    @Test
    void storesInteger() {
        Box<Integer> box = new Box<>(10);
        assertEquals(10, box.get());
        box.set(20);
        assertEquals(20, box.get());
    }
}
