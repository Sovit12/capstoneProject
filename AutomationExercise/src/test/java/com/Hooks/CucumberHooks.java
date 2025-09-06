package com.Hooks;

import com.factory.DriverFactory;
import io.cucumber.java.*;

public class CucumberHooks {

    @Before
    public void beforeScenario(Scenario scenario) {
        System.out.println("Starting scenario: " + scenario.getName());
    }

    @After
    public void afterScenario(Scenario scenario) {
        if (scenario.isFailed()) {
            System.out.println("Scenario failed: " + scenario.getName());
            
        } else {
            System.out.println("Scenario passed: " + scenario.getName());
            
        }
        DriverFactory.quitDriver();  
    }
}
