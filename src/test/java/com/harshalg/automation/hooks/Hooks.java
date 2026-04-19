package com.harshalg.automation.hooks;

import com.harshalg.automation.context.ScenarioContext;
import com.harshalg.automation.driver.DriverFactory;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

/**
 * Cucumber hooks that run before/after each scenario. The @ui tag triggers
 * browser setup/teardown; @api scenarios skip the WebDriver entirely.
 */
public class Hooks {

    private final ScenarioContext context;

    public Hooks(ScenarioContext context) {
        this.context = context;
    }

    @Before(value = "@ui", order = 10)
    public void startBrowser() {
        DriverFactory.initDriver();
    }

    @Before(order = 0)
    public void resetContext() {
        context.clear();
    }

    @After(value = "@ui", order = 10)
    public void captureScreenshotOnFailure(Scenario scenario) {
        WebDriver driver = DriverFactory.getDriver();
        if (scenario.isFailed() && driver != null) {
            try {
                byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
                scenario.attach(screenshot, "image/png", "failure-screenshot");
            } catch (Exception ignored) {
                // If screenshot capture fails, don't break teardown.
            }
        }
    }

    @After(value = "@ui", order = 0)
    public void quitBrowser() {
        DriverFactory.quitDriver();
    }
}
