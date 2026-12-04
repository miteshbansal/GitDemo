package utils;

import org.openqa.selenium.WebDriver;

import java.util.Set;

public class ResuableMethods {

    //public WebDriver driver;

    public static void SwitchWindowToChild(WebDriver driver){
        String currentWindow = driver.getWindowHandle();
        Set<String> tabs = driver.getWindowHandles();
        for(String tab : tabs){
            if(!tab.equals(currentWindow)){
                driver.switchTo().window(tab);
                break;
            }

        }
    }

}
