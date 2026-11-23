package edu.course.lab05;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class TaskFileLoaderTest {
    private static final String HEADER = "id;title;category;estimatedHours;status";

    @TempDir
    Path tempDir;

    private final TaskFileLoader loader = new TaskFileLoader();

    @Test
    void loadValidTask() throws IOException {
        LoadResult result = loader.load(writeTasks("T-101;Prepare release;backend;8;READY"));
        assertTrue(result.getErrors().isEmpty());
        assertEquals(1, result.getTasks().size());
        ProjectTask task = result.getTasks().get(0);
        assertEquals("T-101", task.getId());
        assertEquals("Prepare release", task.getTitle());
        assertEquals("backend", task.getCategory());
        assertEquals(8, task.getEstimatedHours());
        assertEquals(TaskStatus.READY, task.getStatus());
    }

    @Test
    void loadUnicodeTask() throws IOException {
        LoadResult result = loader.load(writeTasks("Т-1;Подготовить отчёт;Документы;3;DONE"));
        assertTrue(result.getErrors().isEmpty());
        ProjectTask task = result.getTasks().get(0);
        assertEquals("Т-1", task.getId());
        assertEquals("Подготовить отчёт", task.getTitle());
        assertEquals("Документы", task.getCategory());
    }

    @Test
    void rejectEmptyField() throws IOException {
        checkInvalidTask("T-1;;backend;3;READY", "title");
    }

    @Test
    void rejectEmptyLastField() throws IOException {
        checkInvalidTask("T-1;Report;backend;3;", "status");
    }

    @Test
    void rejectInvalidNumber() throws IOException {
        checkInvalidTask("T-1;Report;backend;bad;READY", "estimatedHours");
    }

    @Test
    void rejectNonPositiveHours() throws IOException {
        checkInvalidTask("T-1;Report;backend;0;READY", "estimatedHours");
    }

    @Test
    void rejectUnknownStatus() throws IOException {
        checkInvalidTask("T-1;Report;backend;3;UNKNOWN", "status");
    }

    @Test
    void rejectWrongColumnCount() throws IOException {
        checkInvalidTask("T-1;Report;backend;3", "row");
    }

    @Test
    void loadValidRowsAroundErrors() throws IOException {
        Path path = writeTasks("T-1;Report;backend;3;READY", "",
                "T-2;Tests;backend;bad;READY", "T-3;Fix;frontend;5;IN_PROGRESS");
        LoadResult result = loader.load(path);
        assertEquals(2, result.getTasks().size());
        assertEquals("T-1", result.getTasks().get(0).getId());
        assertEquals("T-3", result.getTasks().get(1).getId());
        assertEquals(1, result.getErrors().size());
        assertEquals(4, result.getErrors().get(0).getLineNumber());
        assertEquals("estimatedHours", result.getErrors().get(0).getField());
    }

    @Test
    void rejectWrongHeader() throws IOException {
        Path path = tempDir.resolve("wrong-header.txt");
        Files.write(path, List.of("title;id;category;estimatedHours;status",
                "T-1;Report;backend;3;READY"), StandardCharsets.UTF_8);
        LoadResult result = loader.load(path);
        assertTrue(result.getTasks().isEmpty());
        assertEquals(1, result.getErrors().size());
        assertEquals(1, result.getErrors().get(0).getLineNumber());
        assertEquals("header", result.getErrors().get(0).getField());
    }

    @Test
    void missingFileKeepsCause() {
        Path path = tempDir.resolve("missing.txt");
        DataLoadingException exception = assertThrows(DataLoadingException.class, () -> loader.load(path));
        assertInstanceOf(NoSuchFileException.class, exception.getCause());
    }

    private void checkInvalidTask(String row, String field) throws IOException {
        LoadResult result = loader.load(writeTasks(row));
        assertTrue(result.getTasks().isEmpty());
        assertEquals(1, result.getErrors().size());
        ValidationError error = result.getErrors().get(0);
        assertEquals(2, error.getLineNumber());
        assertEquals(field, error.getField());
        assertFalse(error.getMessage().isBlank());
    }

    private Path writeTasks(String... rows) throws IOException {
        Path path = tempDir.resolve("tasks.txt");
        List<String> lines = new ArrayList<>();
        lines.add(HEADER);
        for (String row : rows) {
            lines.add(row);
        }
        return Files.write(path, lines, StandardCharsets.UTF_8);
    }
}
