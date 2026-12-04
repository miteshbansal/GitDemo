package stepDefinitions;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import pageObjects.LandingPage;
import pageObjects.OffersPage;
import utils.ResuableMethods;
import utils.TestContextSetup;

import java.io.IOException;
import java.util.Set;

public class OfferPageStepDefinition {
    //WebDriver driver;
    public String offerPageProductName;
    TestContextSetup   testContextSetup;

    public OfferPageStepDefinition(TestContextSetup   testContextSetup){
        this.testContextSetup=testContextSetup;
    }

    @When("^User searched for same shortname (.+) in offers page to check if product exist$")
    public void User_searched_for_same_shortname_in_offers_page_to_check_if_product_exist(String shortName) throws InterruptedException, IOException {
        LandingPage landingPage = testContextSetup.pom.getLandingPage();
        landingPage.selectTopDeals();
        ResuableMethods.SwitchWindowToChild(testContextSetup.testBase.manageDriver());
        /*String currentWindow = testContextSetup.driver.getWindowHandle();
        Set<String> tabs = testContextSetup.driver.getWindowHandles();
        for(String tab : tabs){
            if(!tab.equals(currentWindow)){
                testContextSetup.driver.switchTo().window(tab);
                break;
            }

        }*/
        OffersPage offersPage = testContextSetup.pom.getOffersPage();
        offersPage.searchItem(shortName);
        Thread.sleep(2000);
        offerPageProductName = offersPage.getProductName();
        System.out.println("offer Page Product Name is " + offerPageProductName);
    }

    @Then("validate product name in offers page matches with Landing Page")
    public void validate_product_name_in_offers_page_matches_with_Landing_Page() {
        Assert.assertEquals(offerPageProductName, testContextSetup.productName);
    }

}
