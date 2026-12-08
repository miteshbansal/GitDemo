package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LandingPage {
    WebDriver driver;

    public LandingPage(WebDriver driver){
        this.driver = driver;
    }

    By search = By.xpath("//input[@type='search']");
    By productName = By.cssSelector("h4.product-name");
    By topDeals = By.linkText("Top Deals");
    By increment = By.cssSelector("a.increment");
    By addToCart = By.cssSelector(".product-action button");
    By flightBookingLink = By.cssSelector("a[href='https://rahulshettyacademy.com/dropdownsPractise/']");

    public void searchItem(String shortName) /*throws InterruptedException*/{
        driver.findElement(search).sendKeys(shortName);
    }

    public void getSearchText(){
        driver.findElement(search).getText();
    }

    public void incrementQuantity(int quantity){
        int i=quantity-1;
        while(i>0){
            driver.findElement(increment).click();
            i--;
        }
    }

    public void addToCart(){
        driver.findElement(addToCart).click();
    }

    public String getProductName(){
        return driver.findElement(productName).getText();
    }

    public void selectTopDeals(){
        driver.findElement(topDeals).click();
    }

    public String getTitleLandingPage(){
        return driver.getTitle();
    }

    public void clickOnFlighBooking(){
        driver.findElement(flightBookingLink).click();
    }

}
