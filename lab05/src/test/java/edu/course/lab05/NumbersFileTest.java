package edu.course.lab05;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class NumbersFileTest {
    @TempDir
    Path tempDir;

    @Test
    void readNumbersAndKeepValidValues() throws IOException {
        Path file = writeNumbers();
        List<String> lines = Files.readAllLines(file, StandardCharsets.UTF_8);
        assertEquals(List.of("10", "bad", "20"), lines);

        List<Integer> numbers = new ArrayList<>();
        int invalidCount = 0;
        for (String line : lines) {
            try {
                numbers.add(Integer.parseInt(line));
            } catch (NumberFormatException exception) {
                invalidCount++;
            }
        }
        assertEquals(List.of(10, 20), numbers);
        assertEquals(1, invalidCount);
    }

    @Test
    void badLineThrowsNumberFormatException() throws IOException {
        Path file = writeNumbers();
        List<String> lines = Files.readAllLines(file, StandardCharsets.UTF_8);
        String badLine = lines.get(1);
        assertThrows(NumberFormatException.class, () -> Integer.parseInt(badLine));
    }

    private Path writeNumbers() throws IOException {
        Path file = tempDir.resolve("numbers.txt");
        return Files.write(file, List.of("10", "bad", "20"), StandardCharsets.UTF_8);
    }
}
