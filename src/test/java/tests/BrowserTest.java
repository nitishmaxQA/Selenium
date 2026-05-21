package tests;

import base.BaseTest;
import io.qameta.allure.Description;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;
import utils.Action;
import utils.WaitUtils;

import java.time.Duration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

public class BrowserTest extends BaseTest {


    @Test(description = "browser launch and google page loading")
    @Description("luanch chrome and safari and load google screen")
    @Severity(SeverityLevel.BLOCKER)

    public void testGoogle()  {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.manage().window().maximize();
        driver.get("https://amazon.in");

    }
}
