package com.example.todo_app.repository;

import com.example.todo_app.entity.Todo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Todo Repository - Spring Data JPA Repository Interface
 * 
 * WHAT IS A REPOSITORY?
 * A repository is the layer that handles database operations (CRUD).
 * Spring Data JPA is MAGICAL - you just define an interface, and Spring
 * automatically creates the implementation for you!
 * 
 * HOW DOES IT WORK?
 * - JpaRepository<Todo, Long> means this repository handles Todo entities
 *   with Long type primary keys
 * - You get these methods FOR FREE: save(), findById(), findAll(), delete(), etc.
 * 
 * CUSTOM QUERY METHODS:
 * Spring Data JPA can create queries from method names!
 * "findAllByOrderByCreatedAtDesc" becomes:
 *   SELECT * FROM todo ORDER BY created_at DESC
 * 
 * This is called "Query Derivation" - Spring parses the method name and
 * builds the query automatically. No SQL needed!
 */
@Repository
public interface TodoRepository extends JpaRepository<Todo, Long> {
    
    /**
     * Find all todos ordered by creation date (newest first)
     * Spring Data JPA automatically creates this query from the method name!
     */
    List<Todo> findAllByOrderByCreatedAtDesc();
}
