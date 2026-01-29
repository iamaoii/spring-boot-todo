package com.example.todo_app.controller;

import com.example.todo_app.entity.Todo;
import com.example.todo_app.service.TodoService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

/**
 * Todo Controller - The HTTP Request Handler
 * 
 * WHAT IS A CONTROLLER?
 * Controllers handle incoming HTTP requests and return responses.
 * In Spring MVC with Thymeleaf, controllers typically return view names
 * (HTML templates) that get rendered and sent to the browser.
 * 
 * HTMX INTEGRATION:
 * HTMX lets us create dynamic web apps without JavaScript. It works by:
 * 1. Adding special attributes to HTML elements (hx-get, hx-post, etc.)
 * 2. When triggered, HTMX makes an AJAX request to the server
 * 3. The server returns an HTML fragment
 * 4. HTMX swaps the fragment into the page (no full page reload!)
 * 
 * KEY ANNOTATIONS:
 * - @Controller: Marks this as a Spring MVC controller that returns views
 * - @GetMapping, @PostMapping, etc.: Map HTTP methods to handler methods
 * - @PathVariable: Extracts values from the URL path
 * - @ModelAttribute: Binds form data to an object
 */
@Controller
public class TodoController {

    private final TodoService todoService;

    public TodoController(TodoService todoService) {
        this.todoService = todoService;
    }

    /**
     * Home page - displays the todo list
     * URL: GET /
     */
    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("todos", todoService.getAllTodos());
        model.addAttribute("newTodo", new Todo());
        return "index";
    }

    /**
     * Create a new todo - called by HTMX
     * URL: POST /todos
     * 
     * Returns just the todo-list fragment to be swapped in by HTMX
     */
    @PostMapping("/todos")
    public String createTodo(@Valid @ModelAttribute("newTodo") Todo todo,
                            BindingResult bindingResult,
                            Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("todos", todoService.getAllTodos());
            return "index";
        }
        
        todoService.createTodo(todo);
        model.addAttribute("todos", todoService.getAllTodos());
        model.addAttribute("newTodo", new Todo());
        return "fragments/todo-list :: todo-list-with-count";
    }

    /**
     * Toggle todo completion status - called by HTMX
     * URL: PUT /todos/{id}/toggle
     * 
     * Returns the updated todo item fragment
     */
    @PutMapping("/todos/{id}/toggle")
    public String toggleTodo(@PathVariable Long id, Model model) {
        Todo todo = todoService.toggleTodo(id);
        model.addAttribute("todo", todo);
        return "fragments/todo-item :: todo-item";
    }

    /**
     * Delete a todo - called by HTMX
     * URL: DELETE /todos/{id}
     * 
     * Returns the updated todo list with out-of-band task count update
     */
    @DeleteMapping("/todos/{id}")
    public String deleteTodo(@PathVariable Long id, Model model) {
        todoService.deleteTodo(id);
        model.addAttribute("todos", todoService.getAllTodos());
        return "fragments/todo-list :: todo-list-with-count";
    }

    /**
     * Get edit form for a todo - called by HTMX
     * URL: GET /todos/{id}/edit
     */
    @GetMapping("/todos/{id}/edit")
    public String editTodoForm(@PathVariable Long id, Model model) {
        Todo todo = todoService.getTodoById(id)
                .orElseThrow(() -> new RuntimeException("Todo not found"));
        model.addAttribute("todo", todo);
        return "fragments/todo-edit :: todo-edit";
    }

    /**
     * Update a todo - called by HTMX
     * URL: PUT /todos/{id}
     */
    @PutMapping("/todos/{id}")
    public String updateTodo(@PathVariable Long id,
                            @RequestParam String title,
                            @RequestParam(required = false) String description,
                            @RequestParam(required = false) String priority,
                            @RequestParam(required = false) String dueDate,
                            Model model) {
        Todo todo = todoService.updateTodo(id, title, description, priority, dueDate);
        model.addAttribute("todo", todo);
        return "fragments/todo-item :: todo-item";
    }
}
