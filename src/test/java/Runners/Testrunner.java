package Runners;

	

	import io.cucumber.testng.AbstractTestNGCucumberTests;
	import io.cucumber.testng.CucumberOptions;

	/**
	 * Cucumber Test Runner using TestNG
	 * Executes feature files and generates reports
	 */

	
	
	
	@CucumberOptions(
	        features = "src/test/resources/Features",
	        glue = {"stepDefinitions", "hooks"},
	        plugin = {
	                "pretty",
	                "html:target/cucumber-report.html",
	                "json:target/cucumber.json",
	                "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"
	        },
	        monochrome = true,
	        tags = "@login"
	)
	public class Testrunner extends AbstractTestNGCucumberTests {}


	
	
	
	


