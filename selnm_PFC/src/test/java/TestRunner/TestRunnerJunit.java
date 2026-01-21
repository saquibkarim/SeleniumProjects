package TestRunner;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;


	@RunWith(Cucumber.class) 
	@CucumberOptions(features="src/main/resources/features",
			glue = "Stepdefination", 
			plugin = {"pretty", "html:target/html"})
	
	public class TestRunnerJunit {
		
}