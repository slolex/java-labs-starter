package edu.course.lab05;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class TaskFileLoader {
    private static final String HEADER = "id;title;category;estimatedHours;status";
    private static final String[] FIELDS = {"id", "title", "category", "estimatedHours", "status"};

    public LoadResult load(Path path) {
        List<ProjectTask> tasks = new ArrayList<>();
        List<ValidationError> errors = new ArrayList<>();

        try (BufferedReader reader = Files.newBufferedReader(path, StandardCharsets.UTF_8)) {
            String header = reader.readLine();
            if (!HEADER.equals(header)) {
                errors.add(new ValidationError(1, "header", "Неверный заголовок"));
                return new LoadResult(tasks, errors);
            }

            int lineNumber = 1;
            String line = reader.readLine();
            while (line != null) {
                lineNumber++;
                if (!line.isBlank()) {
                    ProjectTask task = parseTask(line, lineNumber, errors);
                    if (task != null) {
                        tasks.add(task);
                    }
                }
                line = reader.readLine();
            }
        } catch (IOException cause) {
            throw new DataLoadingException("Не удалось прочитать файл " + path, cause);
        }

        return new LoadResult(tasks, errors);
    }

    private ProjectTask parseTask(String line, int lineNumber, List<ValidationError> errors) {
        String[] fields = line.split(";", -1);
        if (fields.length != FIELDS.length) {
            errors.add(new ValidationError(lineNumber, "row", "Ожидается 5 полей"));
            return null;
        }

        for (int i = 0; i < fields.length; i++) {
            if (fields[i].isBlank()) {
                errors.add(new ValidationError(lineNumber, FIELDS[i], "Поле не должно быть пустым"));
                return null;
            }
        }

        int hours;
        try {
            hours = Integer.parseInt(fields[3]);
        } catch (NumberFormatException exception) {
            errors.add(new ValidationError(lineNumber, "estimatedHours", "Ожидается целое число"));
            return null;
        }
        if (hours <= 0) {
            errors.add(new ValidationError(lineNumber, "estimatedHours", "Число часов должно быть больше 0"));
            return null;
        }

        TaskStatus status;
        try {
            status = TaskStatus.valueOf(fields[4]);
        } catch (IllegalArgumentException exception) {
            errors.add(new ValidationError(lineNumber, "status", "Неизвестный статус"));
            return null;
        }

        return new ProjectTask(fields[0], fields[1], fields[2], hours, status);
    }
}
