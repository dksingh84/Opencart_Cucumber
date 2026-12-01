package testRunner;
import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
		//features = {".//Features/Login.feature"},
		//features = {".//Features/Registration.feature"},
		  features = {".//Features/Login.feature", ".//Features/Registration.feature"},
		//features = {".//Features/LoginDDTExcel.feature"},
		//features = {".//Features/LoginDDTExcel.feature", ".//Features/Registration.feature"},
		//features = {"@target/rerun.txt"},
		glue = {"stepDefinitions", "hooks"},
		plugin = {
				"pretty", "html:reports/myreport.html",
				"com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:",
				"rerun:target/rerun.txt",
		},
		dryRun=false,
		monochrome=true,
		publish=true
		)
public class TestRunner {
}