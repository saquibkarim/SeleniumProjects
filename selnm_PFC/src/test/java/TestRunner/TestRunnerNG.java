package TestRunner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features="src/main/resources/features",
glue = {"Stepdefination", "Hooks"}, monochrome = true,
plugin = {"pretty", "html:target/html"})

public class TestRunnerNG extends AbstractTestNGCucumberTests{

}
