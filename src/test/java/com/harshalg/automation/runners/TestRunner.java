package com.harshalg.automation.runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.DataProvider;

@CucumberOptions(
        features = "src/test/resources/features",
        glue = {
                "com.harshalg.automation.stepdefs",
                "com.harshalg.automation.hooks"
        },
        plugin = {
                "pretty",
                "html:target/cucumber-reports.html",
                "json:target/cucumber.json",
                "summary"
        },
        monochrome = true
)
public class TestRunner extends AbstractTestNGCucumberTests {

    /** Enables parallel scenario execution when testng.xml sets thread-count. */
    @Override
    @DataProvider(parallel = true)
    public Object[][] scenarios() {
        return super.scenarios();
    }
}
