package cucumberOptions;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.DataProvider;

public class failedTestRunner {

    @CucumberOptions(

            features = "@target/failed_scenarios.txt",
            //dryRun=true, dry run is only for complilation not for actual run
            glue = "stepDefinitions",
            monochrome = true,
            plugin = {
                    "pretty",
                    "html:target/cucumber.html", "json:target/cucumber.json",
                    "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"}
    )
    public class TestNGzrunner extends AbstractTestNGCucumberTests {

        @Override
        @DataProvider(parallel = true)
        public Object[][] scenarios() {
            return super.scenarios();
        }

    }
}
