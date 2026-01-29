package com.example.todo_app;

import org.junit.platform.suite.api.ConfigurationParameter;
import org.junit.platform.suite.api.IncludeEngines;
import org.junit.platform.suite.api.SelectClasspathResource;
import org.junit.platform.suite.api.Suite;

import static io.cucumber.junit.platform.engine.Constants.GLUE_PROPERTY_NAME;
import static io.cucumber.junit.platform.engine.Constants.PLUGIN_PROPERTY_NAME;

/**
 * Cucumber Test Runner
 * 
 * WHAT IS THIS?
 * This class tells JUnit how to run Cucumber tests. It's like a bridge
 * between JUnit (the test framework) and Cucumber (the BDD framework).
 * 
 * KEY ANNOTATIONS:
 * - @Suite: Makes this a JUnit test suite
 * - @IncludeEngines: Uses Cucumber's test engine
 * - @SelectClasspathResource: Where to find .feature files
 * - @ConfigurationParameter(GLUE_PROPERTY_NAME): Where to find step definitions
 * 
 * When you run this class as a JUnit test, it will:
 * 1. Find all .feature files in src/test/resources/features
 * 2. Match each step to methods in the step definitions
 * 3. Execute them and report results
 */
@Suite
@IncludeEngines("cucumber")
@SelectClasspathResource("features")
@ConfigurationParameter(key = GLUE_PROPERTY_NAME, value = "com.example.todo_app.steps")
@ConfigurationParameter(key = PLUGIN_PROPERTY_NAME, value = "pretty, html:target/cucumber-reports.html")
public class CucumberTestRunner {
    // This class is just a marker - all the configuration is in annotations
}
