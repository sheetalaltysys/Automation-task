package com.api.runner;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
        plugin = {"pretty","html:target/api-report"},
        features = "src/test/resources/features",
        glue = {"com.example.tests.api.steps"}
)
public class ApiRunner { }
