package com.example.todo_app.steps;

import com.example.todo_app.entity.Todo;
import com.example.todo_app.repository.TodoRepository;
import com.example.todo_app.service.TodoService;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.cucumber.spring.CucumberContextConfiguration;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Cucumber Step Definitions
 * 
 * WHAT ARE STEP DEFINITIONS?
 * Step definitions are Java methods that match the Gherkin steps in your
 * .feature files. Cucumber uses regex/pattern matching to connect them.
 * 
 * HOW IT WORKS:
 * Feature file says: "When I create a todo with title "Buy groceries""
 * This matches: @When("I create a todo with title {string}")
 * The {string} placeholder captures "Buy groceries" as a method parameter
 * 
 * ANNOTATIONS:
 * - @CucumberContextConfiguration: Configures Spring for Cucumber
 * - @SpringBootTest: Starts the full Spring context for integration testing
 * - @Given, @When, @Then: Match Gherkin keywords
 * 
 * NOTE: This runs with a real H2 database (in-memory), making these
 * integration tests rather than pure unit tests.
 */
@CucumberContextConfiguration
@SpringBootTest
public class TodoStepDefinitions {

    @Autowired
    private TodoService todoService;

    @Autowired
    private TodoRepository todoRepository;

    private Todo currentTodo;
    private List<Todo> todoList;

    /**
     * Clear the database before each scenario
     * This ensures tests don't affect each other
     */
    @Before
    public void setUp() {
        todoRepository.deleteAll();
    }

    // ==================== GIVEN Steps ====================

    @Given("I have no todos")
    public void iHaveNoTodos() {
        todoRepository.deleteAll();
        assertTrue(todoRepository.findAll().isEmpty());
    }

    @Given("I have a todo with title {string}")
    public void iHaveATodoWithTitle(String title) {
        currentTodo = todoService.createTodo(title, null);
        assertNotNull(currentTodo);
    }

    @Given("the todo is not completed")
    public void theTodoIsNotCompleted() {
        assertFalse(currentTodo.isCompleted());
    }

    @Given("I have {int} todos")
    public void iHaveTodos(int count) {
        for (int i = 1; i <= count; i++) {
            todoService.createTodo("Todo " + i, "Description " + i);
        }
        assertEquals(count, todoRepository.count());
    }

    // ==================== WHEN Steps ====================

    @When("I create a todo with title {string} and description {string}")
    public void iCreateATodoWithTitleAndDescription(String title, String description) {
        currentTodo = todoService.createTodo(title, description);
    }

    @When("I toggle the todo completion")
    public void iToggleTheTodoCompletion() {
        currentTodo = todoService.toggleTodo(currentTodo.getId());
    }

    @When("I delete the todo")
    public void iDeleteTheTodo() {
        todoService.deleteTodo(currentTodo.getId());
    }

    @When("I update the todo title to {string}")
    public void iUpdateTheTodoTitleTo(String newTitle) {
        currentTodo = todoService.updateTodo(currentTodo.getId(), newTitle, currentTodo.getDescription(), null, null);
    }

    @When("I request all todos")
    public void iRequestAllTodos() {
        todoList = todoService.getAllTodos();
    }

    // ==================== THEN Steps ====================

    @Then("I should have {int} todo(s)")
    public void iShouldHaveTodos(int expectedCount) {
        assertEquals(expectedCount, todoRepository.count());
    }

    @Then("the todo title should be {string}")
    public void theTodoTitleShouldBe(String expectedTitle) {
        assertEquals(expectedTitle, currentTodo.getTitle());
    }

    @Then("the todo should be completed")
    public void theTodoShouldBeCompleted() {
        assertTrue(currentTodo.isCompleted());
    }

    @Then("I should receive {int} todos")
    public void iShouldReceiveTodos(int expectedCount) {
        assertEquals(expectedCount, todoList.size());
    }
}
