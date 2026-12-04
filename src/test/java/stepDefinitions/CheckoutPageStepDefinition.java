package stepDefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import pageObjects.CheckoutPage;
import pageObjects.LandingPage;
import utils.TestContextSetup;

public class CheckoutPageStepDefinition {
    //public WebDriver driver;
    //public String productName;
    public CheckoutPage checkoutPage;
    TestContextSetup  testContextSetup;


    public CheckoutPageStepDefinition(TestContextSetup  testContextSetup){

        this.testContextSetup = testContextSetup;
        this.checkoutPage = testContextSetup.pom.getCheckoutPage(); // object creation in the constructor since constructor will run first
    }


    @Then("verify user has ability to enter promo code and place the order")
    public void verify_user_has_ability_to_enter_promo_code_and_place_the_order(){


        Assert.assertTrue(checkoutPage.VerifyPromoBtn());
        Assert.assertTrue(checkoutPage.VerifyPlaceOrder());
    }

    @Then("^User proceeds to checkout and validate the (.+) items in checkout page$")
    public void User_proceeds_to_checkout_and_validate_the_Name_items_in_checkout_page(String name) throws InterruptedException {

        checkoutPage.CheckoutItems();
        Thread.sleep(2000);
    }



}
