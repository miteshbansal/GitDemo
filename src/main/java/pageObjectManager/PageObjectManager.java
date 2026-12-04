package pageObjectManager;

import org.openqa.selenium.WebDriver;
import pageObjects.CheckoutPage;
import pageObjects.LandingPage;
import pageObjects.OffersPage;

public class PageObjectManager {


    public WebDriver driver;
    public LandingPage  landingPage;
    public OffersPage offersPage;
    public CheckoutPage checkoutPage;

    public PageObjectManager(WebDriver driver){
        this.driver = driver;
    }

    public LandingPage getLandingPage(){
        return landingPage = new LandingPage(driver);
    }

    public OffersPage getOffersPage(){
        return offersPage = new OffersPage(driver);
    }

    public CheckoutPage getCheckoutPage(){
        return checkoutPage = new CheckoutPage(driver);
    }



}
