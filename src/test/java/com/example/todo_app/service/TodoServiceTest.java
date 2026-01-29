package com.example.todo_app.service;

import com.example.todo_app.entity.Todo;
import com.example.todo_app.repository.TodoRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

/**
 * Unit Tests for TodoService
 * 
 * WHAT ARE UNIT TESTS?
 * Unit tests verify that a single "unit" of code (usually a method) works correctly
 * in isolation. We use mocking to replace dependencies so we only test the logic
 * in our service, not the database.
 * 
 * KEY CONCEPTS:
 * - @Mock: Creates a fake (mock) version of the dependency
 * - @InjectMocks: Creates the service and injects the mocks into it
 * - when().thenReturn(): Sets up what the mock should return
 * - verify(): Checks that a method was called on the mock
 * 
 * WHY USE MOCKITO?
 * We want to test TodoService without actually connecting to a database.
 * Mockito lets us create a fake TodoRepository that returns whatever we want.
 */
@ExtendWith(MockitoExtension.class)
class TodoServiceTest {

    @Mock
    private TodoRepository todoRepository;

    @InjectMocks
    private TodoService todoService;

    private Todo testTodo;

    @BeforeEach
    void setUp() {
        testTodo = new Todo("Test Todo", "Test Description");
        testTodo.setId(1L);
    }

    @Test
    @DisplayName("getAllTodos should return all todos from repository")
    void getAllTodos_ReturnsAllTodos() {
        // Arrange - Set up test data
        Todo todo1 = new Todo("Todo 1", "Description 1");
        Todo todo2 = new Todo("Todo 2", "Description 2");
        List<Todo> expectedTodos = Arrays.asList(todo1, todo2);
        
        // Configure the mock to return our test data
        when(todoRepository.findAllByOrderByCreatedAtDesc()).thenReturn(expectedTodos);

        // Act - Call the method we're testing
        List<Todo> actualTodos = todoService.getAllTodos();

        // Assert - Verify the result
        assertEquals(2, actualTodos.size());
        assertEquals(expectedTodos, actualTodos);
        
        // Verify that the repository method was called exactly once
        verify(todoRepository, times(1)).findAllByOrderByCreatedAtDesc();
    }

    @Test
    @DisplayName("getTodoById should return todo when it exists")
    void getTodoById_WhenExists_ReturnsTodo() {
        when(todoRepository.findById(1L)).thenReturn(Optional.of(testTodo));

        Optional<Todo> result = todoService.getTodoById(1L);

        assertTrue(result.isPresent());
        assertEquals("Test Todo", result.get().getTitle());
    }

    @Test
    @DisplayName("getTodoById should return empty when todo doesn't exist")
    void getTodoById_WhenNotExists_ReturnsEmpty() {
        when(todoRepository.findById(999L)).thenReturn(Optional.empty());

        Optional<Todo> result = todoService.getTodoById(999L);

        assertTrue(result.isEmpty());
    }

    @Test
    @DisplayName("createTodo should save and return new todo")
    void createTodo_SavesAndReturnsTodo() {
        Todo newTodo = new Todo("New Todo", "New Description");
        when(todoRepository.save(any(Todo.class))).thenReturn(newTodo);

        Todo result = todoService.createTodo(newTodo);

        assertNotNull(result);
        assertEquals("New Todo", result.getTitle());
        verify(todoRepository).save(newTodo);
    }

    @Test
    @DisplayName("toggleTodo should flip the completed status")
    void toggleTodo_FlipsCompleteStatus() {
        testTodo.setCompleted(false);
        when(todoRepository.findById(1L)).thenReturn(Optional.of(testTodo));
        when(todoRepository.save(any(Todo.class))).thenAnswer(i -> i.getArguments()[0]);

        Todo result = todoService.toggleTodo(1L);

        assertTrue(result.isCompleted()); // Should be toggled to true
        verify(todoRepository).save(testTodo);
    }

    @Test
    @DisplayName("toggleTodo should throw exception when todo not found")
    void toggleTodo_WhenNotFound_ThrowsException() {
        when(todoRepository.findById(999L)).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class, () -> todoService.toggleTodo(999L));
    }

    @Test
    @DisplayName("deleteTodo should delete when todo exists")
    void deleteTodo_WhenExists_DeletesTodo() {
        when(todoRepository.existsById(1L)).thenReturn(true);
        doNothing().when(todoRepository).deleteById(1L);

        todoService.deleteTodo(1L);

        verify(todoRepository).deleteById(1L);
    }

    @Test
    @DisplayName("deleteTodo should throw exception when todo not found")
    void deleteTodo_WhenNotFound_ThrowsException() {
        when(todoRepository.existsById(999L)).thenReturn(false);

        assertThrows(RuntimeException.class, () -> todoService.deleteTodo(999L));
    }

    @Test
    @DisplayName("updateTodo should update title and description")
    void updateTodo_UpdatesTitleAndDescription() {
        when(todoRepository.findById(1L)).thenReturn(Optional.of(testTodo));
        when(todoRepository.save(any(Todo.class))).thenAnswer(i -> i.getArguments()[0]);

        Todo result = todoService.updateTodo(1L, "Updated Title", "Updated Description", null, null);

        assertEquals("Updated Title", result.getTitle());
        assertEquals("Updated Description", result.getDescription());
    }
}
