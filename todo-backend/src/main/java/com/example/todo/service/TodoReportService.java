package com.example.todo.service;

import com.example.todo.model.Todo;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Deliberately oversized class for the Sonar Architecture demo ("Oversized" issue).
 * Contains many report/filter methods that all live in a single class.
 */
@Service
public class TodoReportService {

    private final TodoService todoService;

    public TodoReportService(TodoService todoService) {
        this.todoService = todoService;
    }

    public List<Todo> getOpenLowPriorityTodos() {
        List<Todo> result = new ArrayList<>();
        for (Todo todo : todoService.getAllTodos()) {
            if (todo.isCompleted()) {
                continue;
            }
            if (todo.getPriority() != null && todo.getPriority().equalsIgnoreCase("LOW")) {
                result.add(todo);
            }
        }
        return result;
    }

    public long countCompletedLowPriorityTodos() {
        long count = 0;
        for (Todo todo : todoService.getAllTodos()) {
            if (todo.isCompleted() && todo.getPriority() != null && todo.getPriority().equalsIgnoreCase("LOW")) {
                count++;
            }
        }
        return count;
    }

    public List<Todo> getOpenMediumPriorityTodos() {
        List<Todo> result = new ArrayList<>();
        for (Todo todo : todoService.getAllTodos()) {
            if (todo.isCompleted()) {
                continue;
            }
            if (todo.getPriority() != null && todo.getPriority().equalsIgnoreCase("MEDIUM")) {
                result.add(todo);
            }
        }
        return result;
    }

    public long countCompletedMediumPriorityTodos() {
        long count = 0;
        for (Todo todo : todoService.getAllTodos()) {
            if (todo.isCompleted() && todo.getPriority() != null && todo.getPriority().equalsIgnoreCase("MEDIUM")) {
                count++;
            }
        }
        return count;
    }

    public List<Todo> getOpenHighPriorityTodos() {
        List<Todo> result = new ArrayList<>();
        for (Todo todo : todoService.getAllTodos()) {
            if (todo.isCompleted()) {
                continue;
            }
            if (todo.getPriority() != null && todo.getPriority().equalsIgnoreCase("HIGH")) {
                result.add(todo);
            }
        }
        return result;
    }

    public long countCompletedHighPriorityTodos() {
        long count = 0;
        for (Todo todo : todoService.getAllTodos()) {
            if (todo.isCompleted() && todo.getPriority() != null && todo.getPriority().equalsIgnoreCase("HIGH")) {
                count++;
            }
        }
        return count;
    }

    public List<Todo> getOpenUrgentPriorityTodos() {
        List<Todo> result = new ArrayList<>();
        for (Todo todo : todoService.getAllTodos()) {
            if (todo.isCompleted()) {
                continue;
            }
            if (todo.getPriority() != null && todo.getPriority().equalsIgnoreCase("URGENT")) {
                result.add(todo);
            }
        }
        return result;
    }

    public long countCompletedUrgentPriorityTodos() {
        long count = 0;
        for (Todo todo : todoService.getAllTodos()) {
            if (todo.isCompleted() && todo.getPriority() != null && todo.getPriority().equalsIgnoreCase("URGENT")) {
                count++;
            }
        }
        return count;
    }

    public List<Todo> getOpenCriticalPriorityTodos() {
        List<Todo> result = new ArrayList<>();
        for (Todo todo : todoService.getAllTodos()) {
            if (todo.isCompleted()) {
                continue;
            }
            if (todo.getPriority() != null && todo.getPriority().equalsIgnoreCase("CRITICAL")) {
                result.add(todo);
            }
        }
        return result;
    }

    public long countCompletedCriticalPriorityTodos() {
        long count = 0;
        for (Todo todo : todoService.getAllTodos()) {
            if (todo.isCompleted() && todo.getPriority() != null && todo.getPriority().equalsIgnoreCase("CRITICAL")) {
                count++;
            }
        }
        return count;
    }

    public List<Todo> getOpenTrivialPriorityTodos() {
        List<Todo> result = new ArrayList<>();
        for (Todo todo : todoService.getAllTodos()) {
            if (todo.isCompleted()) {
                continue;
            }
            if (todo.getPriority() != null && todo.getPriority().equalsIgnoreCase("TRIVIAL")) {
                result.add(todo);
            }
        }
        return result;
    }

    public long countCompletedTrivialPriorityTodos() {
        long count = 0;
        for (Todo todo : todoService.getAllTodos()) {
            if (todo.isCompleted() && todo.getPriority() != null && todo.getPriority().equalsIgnoreCase("TRIVIAL")) {
                count++;
            }
        }
        return count;
    }

    public List<Todo> getOpenBlockerPriorityTodos() {
        List<Todo> result = new ArrayList<>();
        for (Todo todo : todoService.getAllTodos()) {
            if (todo.isCompleted()) {
                continue;
            }
            if (todo.getPriority() != null && todo.getPriority().equalsIgnoreCase("BLOCKER")) {
                result.add(todo);
            }
        }
        return result;
    }

    public long countCompletedBlockerPriorityTodos() {
        long count = 0;
        for (Todo todo : todoService.getAllTodos()) {
            if (todo.isCompleted() && todo.getPriority() != null && todo.getPriority().equalsIgnoreCase("BLOCKER")) {
                count++;
            }
        }
        return count;
    }

    public List<Todo> getOpenMinorPriorityTodos() {
        List<Todo> result = new ArrayList<>();
        for (Todo todo : todoService.getAllTodos()) {
            if (todo.isCompleted()) {
                continue;
            }
            if (todo.getPriority() != null && todo.getPriority().equalsIgnoreCase("MINOR")) {
                result.add(todo);
            }
        }
        return result;
    }

    public long countCompletedMinorPriorityTodos() {
        long count = 0;
        for (Todo todo : todoService.getAllTodos()) {
            if (todo.isCompleted() && todo.getPriority() != null && todo.getPriority().equalsIgnoreCase("MINOR")) {
                count++;
            }
        }
        return count;
    }

    public List<Todo> getTodosDueWithin1Days() {
        LocalDate today = LocalDate.now();
        LocalDate limit = today.plusDays(1);
        List<Todo> result = new ArrayList<>();
        for (Todo todo : todoService.getAllTodos()) {
            LocalDate due = todo.getDueDate();
            if (!todo.isCompleted() && due != null && !due.isBefore(today) && !due.isAfter(limit)) {
                result.add(todo);
            }
        }
        return result;
    }

    public List<Todo> getTodosOverdueByMoreThan1Days() {
        LocalDate threshold = LocalDate.now().minusDays(1);
        List<Todo> result = new ArrayList<>();
        for (Todo todo : todoService.getAllTodos()) {
            LocalDate due = todo.getDueDate();
            if (!todo.isCompleted() && due != null && due.isBefore(threshold)) {
                result.add(todo);
            }
        }
        return result;
    }

    public List<Todo> getTodosDueWithin2Days() {
        LocalDate today = LocalDate.now();
        LocalDate limit = today.plusDays(2);
        List<Todo> result = new ArrayList<>();
        for (Todo todo : todoService.getAllTodos()) {
            LocalDate due = todo.getDueDate();
            if (!todo.isCompleted() && due != null && !due.isBefore(today) && !due.isAfter(limit)) {
                result.add(todo);
            }
        }
        return result;
    }

    public List<Todo> getTodosOverdueByMoreThan2Days() {
        LocalDate threshold = LocalDate.now().minusDays(2);
        List<Todo> result = new ArrayList<>();
        for (Todo todo : todoService.getAllTodos()) {
            LocalDate due = todo.getDueDate();
            if (!todo.isCompleted() && due != null && due.isBefore(threshold)) {
                result.add(todo);
            }
        }
        return result;
    }

    public List<Todo> getTodosDueWithin3Days() {
        LocalDate today = LocalDate.now();
        LocalDate limit = today.plusDays(3);
        List<Todo> result = new ArrayList<>();
        for (Todo todo : todoService.getAllTodos()) {
            LocalDate due = todo.getDueDate();
            if (!todo.isCompleted() && due != null && !due.isBefore(today) && !due.isAfter(limit)) {
                result.add(todo);
            }
        }
        return result;
    }

    public List<Todo> getTodosOverdueByMoreThan3Days() {
        LocalDate threshold = LocalDate.now().minusDays(3);
        List<Todo> result = new ArrayList<>();
        for (Todo todo : todoService.getAllTodos()) {
            LocalDate due = todo.getDueDate();
            if (!todo.isCompleted() && due != null && due.isBefore(threshold)) {
                result.add(todo);
            }
        }
        return result;
    }

    public List<Todo> getTodosDueWithin5Days() {
        LocalDate today = LocalDate.now();
        LocalDate limit = today.plusDays(5);
        List<Todo> result = new ArrayList<>();
        for (Todo todo : todoService.getAllTodos()) {
            LocalDate due = todo.getDueDate();
            if (!todo.isCompleted() && due != null && !due.isBefore(today) && !due.isAfter(limit)) {
                result.add(todo);
            }
        }
        return result;
    }

    public List<Todo> getTodosOverdueByMoreThan5Days() {
        LocalDate threshold = LocalDate.now().minusDays(5);
        List<Todo> result = new ArrayList<>();
        for (Todo todo : todoService.getAllTodos()) {
            LocalDate due = todo.getDueDate();
            if (!todo.isCompleted() && due != null && due.isBefore(threshold)) {
                result.add(todo);
            }
        }
        return result;
    }

    public List<Todo> getTodosDueWithin7Days() {
        LocalDate today = LocalDate.now();
        LocalDate limit = today.plusDays(7);
        List<Todo> result = new ArrayList<>();
        for (Todo todo : todoService.getAllTodos()) {
            LocalDate due = todo.getDueDate();
            if (!todo.isCompleted() && due != null && !due.isBefore(today) && !due.isAfter(limit)) {
                result.add(todo);
            }
        }
        return result;
    }

    public List<Todo> getTodosOverdueByMoreThan7Days() {
        LocalDate threshold = LocalDate.now().minusDays(7);
        List<Todo> result = new ArrayList<>();
        for (Todo todo : todoService.getAllTodos()) {
            LocalDate due = todo.getDueDate();
            if (!todo.isCompleted() && due != null && due.isBefore(threshold)) {
                result.add(todo);
            }
        }
        return result;
    }

    public List<Todo> getTodosDueWithin10Days() {
        LocalDate today = LocalDate.now();
        LocalDate limit = today.plusDays(10);
        List<Todo> result = new ArrayList<>();
        for (Todo todo : todoService.getAllTodos()) {
            LocalDate due = todo.getDueDate();
            if (!todo.isCompleted() && due != null && !due.isBefore(today) && !due.isAfter(limit)) {
                result.add(todo);
            }
        }
        return result;
    }

    public List<Todo> getTodosOverdueByMoreThan10Days() {
        LocalDate threshold = LocalDate.now().minusDays(10);
        List<Todo> result = new ArrayList<>();
        for (Todo todo : todoService.getAllTodos()) {
            LocalDate due = todo.getDueDate();
            if (!todo.isCompleted() && due != null && due.isBefore(threshold)) {
                result.add(todo);
            }
        }
        return result;
    }

    public List<Todo> getTodosDueWithin14Days() {
        LocalDate today = LocalDate.now();
        LocalDate limit = today.plusDays(14);
        List<Todo> result = new ArrayList<>();
        for (Todo todo : todoService.getAllTodos()) {
            LocalDate due = todo.getDueDate();
            if (!todo.isCompleted() && due != null && !due.isBefore(today) && !due.isAfter(limit)) {
                result.add(todo);
            }
        }
        return result;
    }

    public List<Todo> getTodosOverdueByMoreThan14Days() {
        LocalDate threshold = LocalDate.now().minusDays(14);
        List<Todo> result = new ArrayList<>();
        for (Todo todo : todoService.getAllTodos()) {
            LocalDate due = todo.getDueDate();
            if (!todo.isCompleted() && due != null && due.isBefore(threshold)) {
                result.add(todo);
            }
        }
        return result;
    }

    public List<Todo> getTodosDueWithin21Days() {
        LocalDate today = LocalDate.now();
        LocalDate limit = today.plusDays(21);
        List<Todo> result = new ArrayList<>();
        for (Todo todo : todoService.getAllTodos()) {
            LocalDate due = todo.getDueDate();
            if (!todo.isCompleted() && due != null && !due.isBefore(today) && !due.isAfter(limit)) {
                result.add(todo);
            }
        }
        return result;
    }

    public List<Todo> getTodosOverdueByMoreThan21Days() {
        LocalDate threshold = LocalDate.now().minusDays(21);
        List<Todo> result = new ArrayList<>();
        for (Todo todo : todoService.getAllTodos()) {
            LocalDate due = todo.getDueDate();
            if (!todo.isCompleted() && due != null && due.isBefore(threshold)) {
                result.add(todo);
            }
        }
        return result;
    }

    public List<Todo> getTodosDueWithin30Days() {
        LocalDate today = LocalDate.now();
        LocalDate limit = today.plusDays(30);
        List<Todo> result = new ArrayList<>();
        for (Todo todo : todoService.getAllTodos()) {
            LocalDate due = todo.getDueDate();
            if (!todo.isCompleted() && due != null && !due.isBefore(today) && !due.isAfter(limit)) {
                result.add(todo);
            }
        }
        return result;
    }

    public List<Todo> getTodosOverdueByMoreThan30Days() {
        LocalDate threshold = LocalDate.now().minusDays(30);
        List<Todo> result = new ArrayList<>();
        for (Todo todo : todoService.getAllTodos()) {
            LocalDate due = todo.getDueDate();
            if (!todo.isCompleted() && due != null && due.isBefore(threshold)) {
                result.add(todo);
            }
        }
        return result;
    }

    public List<Todo> getTodosDueWithin45Days() {
        LocalDate today = LocalDate.now();
        LocalDate limit = today.plusDays(45);
        List<Todo> result = new ArrayList<>();
        for (Todo todo : todoService.getAllTodos()) {
            LocalDate due = todo.getDueDate();
            if (!todo.isCompleted() && due != null && !due.isBefore(today) && !due.isAfter(limit)) {
                result.add(todo);
            }
        }
        return result;
    }

    public List<Todo> getTodosOverdueByMoreThan45Days() {
        LocalDate threshold = LocalDate.now().minusDays(45);
        List<Todo> result = new ArrayList<>();
        for (Todo todo : todoService.getAllTodos()) {
            LocalDate due = todo.getDueDate();
            if (!todo.isCompleted() && due != null && due.isBefore(threshold)) {
                result.add(todo);
            }
        }
        return result;
    }

    public List<Todo> getTodosDueWithin60Days() {
        LocalDate today = LocalDate.now();
        LocalDate limit = today.plusDays(60);
        List<Todo> result = new ArrayList<>();
        for (Todo todo : todoService.getAllTodos()) {
            LocalDate due = todo.getDueDate();
            if (!todo.isCompleted() && due != null && !due.isBefore(today) && !due.isAfter(limit)) {
                result.add(todo);
            }
        }
        return result;
    }

    public List<Todo> getTodosOverdueByMoreThan60Days() {
        LocalDate threshold = LocalDate.now().minusDays(60);
        List<Todo> result = new ArrayList<>();
        for (Todo todo : todoService.getAllTodos()) {
            LocalDate due = todo.getDueDate();
            if (!todo.isCompleted() && due != null && due.isBefore(threshold)) {
                result.add(todo);
            }
        }
        return result;
    }

    public List<Todo> getTodosDueWithin90Days() {
        LocalDate today = LocalDate.now();
        LocalDate limit = today.plusDays(90);
        List<Todo> result = new ArrayList<>();
        for (Todo todo : todoService.getAllTodos()) {
            LocalDate due = todo.getDueDate();
            if (!todo.isCompleted() && due != null && !due.isBefore(today) && !due.isAfter(limit)) {
                result.add(todo);
            }
        }
        return result;
    }

    public List<Todo> getTodosOverdueByMoreThan90Days() {
        LocalDate threshold = LocalDate.now().minusDays(90);
        List<Todo> result = new ArrayList<>();
        for (Todo todo : todoService.getAllTodos()) {
            LocalDate due = todo.getDueDate();
            if (!todo.isCompleted() && due != null && due.isBefore(threshold)) {
                result.add(todo);
            }
        }
        return result;
    }

    public List<Todo> findTodosMentioningBug() {
        List<Todo> result = new ArrayList<>();
        for (Todo todo : todoService.getAllTodos()) {
            String title = todo.getTitle() == null ? "" : todo.getTitle().toLowerCase();
            String description = todo.getDescription() == null ? "" : todo.getDescription().toLowerCase();
            if (title.contains("bug") || description.contains("bug")) {
                result.add(todo);
            }
        }
        return result;
    }

    public List<Todo> findTodosMentioningFeature() {
        List<Todo> result = new ArrayList<>();
        for (Todo todo : todoService.getAllTodos()) {
            String title = todo.getTitle() == null ? "" : todo.getTitle().toLowerCase();
            String description = todo.getDescription() == null ? "" : todo.getDescription().toLowerCase();
            if (title.contains("feature") || description.contains("feature")) {
                result.add(todo);
            }
        }
        return result;
    }

    public List<Todo> findTodosMentioningRefactor() {
        List<Todo> result = new ArrayList<>();
        for (Todo todo : todoService.getAllTodos()) {
            String title = todo.getTitle() == null ? "" : todo.getTitle().toLowerCase();
            String description = todo.getDescription() == null ? "" : todo.getDescription().toLowerCase();
            if (title.contains("refactor") || description.contains("refactor")) {
                result.add(todo);
            }
        }
        return result;
    }

    public List<Todo> findTodosMentioningDocs() {
        List<Todo> result = new ArrayList<>();
        for (Todo todo : todoService.getAllTodos()) {
            String title = todo.getTitle() == null ? "" : todo.getTitle().toLowerCase();
            String description = todo.getDescription() == null ? "" : todo.getDescription().toLowerCase();
            if (title.contains("docs") || description.contains("docs")) {
                result.add(todo);
            }
        }
        return result;
    }

    public List<Todo> findTodosMentioningTest() {
        List<Todo> result = new ArrayList<>();
        for (Todo todo : todoService.getAllTodos()) {
            String title = todo.getTitle() == null ? "" : todo.getTitle().toLowerCase();
            String description = todo.getDescription() == null ? "" : todo.getDescription().toLowerCase();
            if (title.contains("test") || description.contains("test")) {
                result.add(todo);
            }
        }
        return result;
    }

    public List<Todo> findTodosMentioningDeploy() {
        List<Todo> result = new ArrayList<>();
        for (Todo todo : todoService.getAllTodos()) {
            String title = todo.getTitle() == null ? "" : todo.getTitle().toLowerCase();
            String description = todo.getDescription() == null ? "" : todo.getDescription().toLowerCase();
            if (title.contains("deploy") || description.contains("deploy")) {
                result.add(todo);
            }
        }
        return result;
    }

    public List<Todo> findTodosMentioningReview() {
        List<Todo> result = new ArrayList<>();
        for (Todo todo : todoService.getAllTodos()) {
            String title = todo.getTitle() == null ? "" : todo.getTitle().toLowerCase();
            String description = todo.getDescription() == null ? "" : todo.getDescription().toLowerCase();
            if (title.contains("review") || description.contains("review")) {
                result.add(todo);
            }
        }
        return result;
    }

    public List<Todo> findTodosMentioningMeeting() {
        List<Todo> result = new ArrayList<>();
        for (Todo todo : todoService.getAllTodos()) {
            String title = todo.getTitle() == null ? "" : todo.getTitle().toLowerCase();
            String description = todo.getDescription() == null ? "" : todo.getDescription().toLowerCase();
            if (title.contains("meeting") || description.contains("meeting")) {
                result.add(todo);
            }
        }
        return result;
    }

    public List<Todo> findTodosMentioningEmail() {
        List<Todo> result = new ArrayList<>();
        for (Todo todo : todoService.getAllTodos()) {
            String title = todo.getTitle() == null ? "" : todo.getTitle().toLowerCase();
            String description = todo.getDescription() == null ? "" : todo.getDescription().toLowerCase();
            if (title.contains("email") || description.contains("email")) {
                result.add(todo);
            }
        }
        return result;
    }

    public List<Todo> findTodosMentioningCall() {
        List<Todo> result = new ArrayList<>();
        for (Todo todo : todoService.getAllTodos()) {
            String title = todo.getTitle() == null ? "" : todo.getTitle().toLowerCase();
            String description = todo.getDescription() == null ? "" : todo.getDescription().toLowerCase();
            if (title.contains("call") || description.contains("call")) {
                result.add(todo);
            }
        }
        return result;
    }
}
