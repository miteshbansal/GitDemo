package stepDefinitions;

import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import utils.TestContextSetup;

import java.io.File;
import java.io.IOException;

public class Hooks {
    TestContextSetup testContextSetup;

    public Hooks(TestContextSetup testContextSetup ){
        this.testContextSetup = testContextSetup;
    }

    @After
    public void tearDown() throws IOException {
        testContextSetup.testBase.manageDriver().quit();
    }

    @AfterStep
    public void AddScreenshot(Scenario scenario) throws IOException { //Scenario cucumber class

        if(scenario.isFailed()){
            File sourcePath = ((TakesScreenshot)testContextSetup.testBase.manageDriver()).getScreenshotAs(OutputType.FILE);
            byte[] fileContent = FileUtils.readFileToByteArray(sourcePath);
            scenario.attach(fileContent, "image/png", scenario.getName());
        }
    }


}
