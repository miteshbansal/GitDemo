package utils;

import org.openqa.selenium.WebDriver;
import pageObjectManager.PageObjectManager;

import java.io.IOException;

public class TestContextSetup {

    public WebDriver driver;
    public String productName;
    public PageObjectManager pom;
    public TestBase testBase;

    public TestContextSetup() throws IOException {
        testBase = new TestBase();
        pom = new PageObjectManager(testBase.manageDriver());
    }

}
