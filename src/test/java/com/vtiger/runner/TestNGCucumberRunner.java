package com.vtiger.runner;
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "src/test/resources/feature/",
        glue = "com.vtiger.steps",
        dryRun = false,
        tags = "@maitreyee",
        plugin = {"html:target/cucumber-reports.html", "json:target/cucumber.json"}
)

public class TestNGCucumberRunner extends AbstractTestNGCucumberTests {

}
