package tr.edu.sakarya.bil002.selenium.runner;

import static io.cucumber.junit.platform.engine.Constants.GLUE_PROPERTY_NAME;
import static io.cucumber.junit.platform.engine.Constants.PLUGIN_PROPERTY_NAME;

import org.junit.platform.suite.api.ConfigurationParameter;
import org.junit.platform.suite.api.IncludeEngines;
import org.junit.platform.suite.api.SelectClasspathResource;
import org.junit.platform.suite.api.Suite;

/**
 * Cucumber senaryolarını JUnit 5 Platform Suite üzerinden çalıştırır.
 * Feature dosyaları: src/test/resources/features
 * Adım tanımları ve kancalar (hooks): tr.edu.sakarya.bil002.selenium.stepdefs
 * HTML raporu: target/cucumber-reports/cucumber.html
 */
@Suite
@IncludeEngines("cucumber")
@SelectClasspathResource("features")
@ConfigurationParameter(key = GLUE_PROPERTY_NAME, value = "tr.edu.sakarya.bil002.selenium.stepdefs")
@ConfigurationParameter(key = PLUGIN_PROPERTY_NAME,
        value = "pretty, html:target/cucumber-reports/cucumber.html")
public class CucumberTestRunner {
}
