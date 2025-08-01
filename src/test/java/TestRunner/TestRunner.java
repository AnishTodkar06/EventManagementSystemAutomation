package TestRunner;


import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
    features = "src/test/resources/Features",              // Feature file location
    glue = {"stepDefinitions","hooks"},                              // Step Definitions package
    plugin = {
    		"pretty",
	        "html:target/cucumber-html-report.html",
	        "json:target/cucumber.json",
	        "rerun:target/rerun.txt",
	        "TestRunner.CucumberExtentReportPlugin"                       // JSON report (optional)
    },
    monochrome = true                                  // Cleaner console output
                                          
)
public class TestRunner extends AbstractTestNGCucumberTests {
}