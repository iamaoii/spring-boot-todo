# Cucumber Feature File for Todo App
# 
# WHAT IS CUCUMBER/BDD?
# Cucumber is a tool for Behavior-Driven Development (BDD).
# It lets you write tests in plain English using Gherkin syntax.
# Non-technical stakeholders can read and even write these tests!
#
# GHERKIN SYNTAX:
# - Feature: Describes the feature being tested
# - Scenario: A specific test case
# - Given: Sets up the initial state (preconditions)
# - When: Describes the action being performed
# - Then: Describes the expected outcome
# - And/But: Continues any of the above
#
# Each step maps to a Java method in the step definitions file.

Feature: Todo Management
  As a user of the Todo App
  I want to manage my todos
  So that I can keep track of my tasks

  Scenario: Create a new todo
    Given I have no todos
    When I create a todo with title "Buy groceries" and description "Milk, eggs, bread"
    Then I should have 1 todo
    And the todo title should be "Buy groceries"

  Scenario: Toggle todo completion
    Given I have a todo with title "Complete homework"
    And the todo is not completed
    When I toggle the todo completion
    Then the todo should be completed

  Scenario: Delete a todo
    Given I have a todo with title "Old task"
    When I delete the todo
    Then I should have 0 todos

  Scenario: Update a todo
    Given I have a todo with title "Original title"
    When I update the todo title to "Updated title"
    Then the todo title should be "Updated title"

  Scenario: List all todos
    Given I have 3 todos
    When I request all todos
    Then I should receive 3 todos
