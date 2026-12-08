package stepDefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import pageObjectManager.PageObjectManager;
import pageObjects.LandingPage;
import utils.TestContextSetup;

import java.util.Set;

public class LandingPageStepDefinition {
    //public WebDriver driver;
    //public String productName;
    LandingPage landingPage;
    TestContextSetup  testContextSetup;


    public LandingPageStepDefinition(TestContextSetup  testContextSetup){
        this.testContextSetup = testContextSetup;
        this.landingPage = testContextSetup.pom.getLandingPage();
    }

    @Given("User is on GreenCart Landing page")
    public void User_is_on_GreenCart_Landing_page() {
        Assert.assertTrue(landingPage.getTitleLandingPage().contains("GreenKart"));
    }
    @When("^User searched with short name (.+) and extracted actual name of the product$")
    public void User_searched_with_short_name_tom_and_extracted_actual_name_of_the_product(String shortName) throws InterruptedException {

        landingPage.searchItem(shortName);
        /*LandingPage landingPage = new LandingPage(testContextSetup.driver);
        landingPage.searchItem(shortName);*/
        Thread.sleep(2000);
        testContextSetup.productName = landingPage.getProductName().split("-")[0].trim();
        System.out.println("Landing page Product Name : " + testContextSetup.productName);
    }

    @Then("Add {string} items of the selected product to the cart")
    public void Add_3_items_of_the_selected_product_to_cart(String quantity){
        landingPage.incrementQuantity(Integer.parseInt(quantity));
        landingPage.addToCart();
    }

    @Then("User clicks on Flight Booking link")
    public void click_on_Flight_Booking_link(String quantity){
        landingPage.clickOnFlighBooking();
    }


}
