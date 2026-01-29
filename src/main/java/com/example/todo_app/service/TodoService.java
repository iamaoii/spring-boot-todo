package com.example.todo_app.service;

import com.example.todo_app.entity.Todo;
import com.example.todo_app.repository.TodoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

/**
 * Todo Service - Business Logic Layer
 * 
 * WHAT IS A SERVICE?
 * The service layer contains your business logic. It sits between the
 * Controller (which handles HTTP requests) and the Repository (which
 * handles database operations).
 * 
 * WHY HAVE A SERVICE LAYER?
 * 1. Separation of Concerns: Controllers handle HTTP, Services handle logic
 * 2. Reusability: Multiple controllers can use the same service
 * 3. Testability: Easy to unit test without HTTP concerns
 * 4. Transaction Management: @Transactional ensures data consistency
 * 
 * KEY ANNOTATIONS:
 * - @Service: Marks this as a Spring-managed service bean
 * - @Transactional: Wraps methods in database transactions
 */
@Service
@Transactional
public class TodoService {

    private final TodoRepository todoRepository;

    /**
     * Constructor Injection - Spring's preferred way of dependency injection
     * Spring automatically injects the TodoRepository instance here
     */
    public TodoService(TodoRepository todoRepository) {
        this.todoRepository = todoRepository;
    }

    /**
     * Get all todos, sorted by creation date (newest first)
     */
    @Transactional(readOnly = true)
    public List<Todo> getAllTodos() {
        return todoRepository.findAllByOrderByCreatedAtDesc();
    }

    /**
     * Find a todo by its ID
     * Returns Optional to handle the case when todo doesn't exist
     */
    @Transactional(readOnly = true)
    public Optional<Todo> getTodoById(Long id) {
        return todoRepository.findById(id);
    }

    /**
     * Create a new todo
     */
    public Todo createTodo(Todo todo) {
        return todoRepository.save(todo);
    }

    /**
     * Create a todo from title and description
     */
    public Todo createTodo(String title, String description) {
        Todo todo = new Todo(title, description);
        return todoRepository.save(todo);
    }

    /**
     * Update an existing todo
     */
    public Todo updateTodo(Long id, String title, String description, String priority, String dueDate) {
        Todo todo = todoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Todo not found with id: " + id));
        
        todo.setTitle(title);
        todo.setDescription(description);
        if (priority != null && !priority.isEmpty()) {
            todo.setPriority(Todo.Priority.valueOf(priority));
        }
        if (dueDate != null && !dueDate.isEmpty()) {
            todo.setDueDate(java.time.LocalDate.parse(dueDate));
        } else {
            todo.setDueDate(null);
        }
        return todoRepository.save(todo);
    }

    /**
     * Toggle the completed status of a todo
     */
    public Todo toggleTodo(Long id) {
        Todo todo = todoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Todo not found with id: " + id));
        
        todo.setCompleted(!todo.isCompleted());
        return todoRepository.save(todo);
    }

    /**
     * Delete a todo by ID
     */
    public void deleteTodo(Long id) {
        if (!todoRepository.existsById(id)) {
            throw new RuntimeException("Todo not found with id: " + id);
        }
        todoRepository.deleteById(id);
    }
}
