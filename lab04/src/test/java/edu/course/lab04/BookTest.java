package edu.course.lab04;

import java.util.HashMap;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class BookTest {
    @Test
    void findByEqualBook() {
        Book first = new Book("978-1", "Java");
        Book second = new Book("978-1", "Другое название");
        HashMap<Book, String> books = new HashMap<>();
        books.put(first, "Есть в библиотеке");
        assertNotSame(first, second);
        assertEquals(first, second);
        assertEquals(first.hashCode(), second.hashCode());
        assertEquals("Есть в библиотеке", books.get(second));
    }

    @Test
    void differentIsbn() {
        Book first = new Book("978-1", "Java");
        Book second = new Book("978-2", "Java");
        assertNotEquals(first, second);
    }

    @Test
    void compareWithNullAndOtherType() {
        Book book = new Book("978-1", "Java");
        assertFalse(book.equals(null));
        assertFalse(book.equals("978-1"));
    }

    @Test
    void createInvalidBook() {
        assertThrows(IllegalArgumentException.class, () -> new Book(null, "Java"));
        assertThrows(IllegalArgumentException.class, () -> new Book(" ", "Java"));
        assertThrows(IllegalArgumentException.class, () -> new Book("978-1", null));
        assertThrows(IllegalArgumentException.class, () -> new Book("978-1", " "));
    }
}
