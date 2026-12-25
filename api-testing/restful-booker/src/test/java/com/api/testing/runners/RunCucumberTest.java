package com.api.testing.runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "src/test/resources/features",
        glue = {"com.api.testing.hooks", "com.api.testing.steps"},
        tags = "not @known-bugs",
        plugin = {"pretty", "html:target/cucumber.html"}
)

public class RunCucumberTest extends AbstractTestNGCucumberTests {

}
