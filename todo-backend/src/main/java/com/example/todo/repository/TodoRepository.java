package com.example.todo.repository;

import com.example.todo.model.Todo;
import com.example.todo.service.TodoService;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TodoRepository extends JpaRepository<Todo, Long> {

    // Deliberate architecture violation for the demo: repository -> service
    default Todo saveAndNotify(Todo todo, TodoService todoService) {
        Todo saved = save(todo);
        todoService.onTodoSaved(saved);
        return saved;
    }
}
