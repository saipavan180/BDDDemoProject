package runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions
(
		features = "src/test/java/feature/SignIn.feature",
		glue = "stepdefinition",
		plugin = {"pretty", "html:target/TestReport.html"},
		monochrome = true
)
public class Mytestrunner extends AbstractTestNGCucumberTests{

}
