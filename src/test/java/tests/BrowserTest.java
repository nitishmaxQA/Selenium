package tests;

import base.BaseTest;
import io.qameta.allure.Description;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;
import pages.BrowserPage;
import utils.Action;
import utils.WaitUtils;

import java.time.Duration;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;


public class BrowserTest extends BaseTest {
        

    @Test(description = "open browsers, get countries list and open google in new tab",  invocationCount = 1, priority = 0,
    enabled = true)
    @Description("open browsers, get countries list and open google in new tab")
    @Severity(SeverityLevel.BLOCKER)

    public void launchBrowser()  {
        driver.manage().window().maximize();
        driver.get("https://www.countries-ofthe-world.com/capitals-of-the-world.html");
        String text = Action.getText(BrowserPage.getCapitalCity);
        System.out.println(text);
        driver.findElement(BrowserPage.asianCountries).click();
        driver.switchTo().newWindow(WindowType.TAB);
        driver.get("https://google.com");




    }


    @Test(description = "open flipkart and search iPhone",  invocationCount = 1, priority = 1,
    enabled = true)
    @Description("launch flipkart and search iPhone")
    @Severity(SeverityLevel.BLOCKER)

    public void launchFlipkartr()  {
        driver.manage().window().maximize();
        driver.get("https://flipkart.com");
        Action.click(BrowserPage.flipkartCrossButton);
        Action.enterText(BrowserPage.flipkartSearchBox,"iphone");
        Action.pressEnter();
            System.out.println( "5g are"+  Action.getText(BrowserPage.selectNetworkType));



        try {
            WaitUtils.waitForClickability(BrowserPage.selectNetworkType);
            Action.click(BrowserPage.selectNetworkType2);

        } catch (StaleElementReferenceException e) {


            WaitUtils.waitForVisibility(BrowserPage.selectNetworkType);
            Action.click(BrowserPage.selectNetworkType2);
        }

        WaitUtils.waitForClickability(BrowserPage.select5G);
        Action.click(BrowserPage.select5G);

    }

@Test (description = "get first 10 iphone list", invocationCount = 1, priority = 2, enabled = true)
    public void fetch10iPhoneList() throws InterruptedException {
        driver.manage().window().maximize();
        driver.get("https://flipkart.com");
        Action.click(BrowserPage.flipkartCrossButton);
        Action.enterText(BrowserPage.flipkartSearchBox,"iphone");
        Action.pressEnter();
    for (int i = 0; i <10 ; i++) {
        int attempts =0;
        while (attempts<3){
            try {
                List<WebElement> products = Action.findAllElements(BrowserPage.productList);

                System.out.println("available iPhones are : "+ products.get(i).getText());
                break;

            } catch (StaleElementReferenceException e) {
                attempts++;
                System.out.println("Stale element. Retrying attempt: "
                        + attempts);
            }
        }
    }





    }



}
