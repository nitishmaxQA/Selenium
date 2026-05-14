package tests;

import base.BaseTest;
import io.qameta.allure.Description;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.testng.annotations.Test;

public class BrowserTest extends BaseTest {


    @Test(description = "browser launch and google page loading")
    @Description("luanch chrome and safari and load google screen")
    @Severity(SeverityLevel.BLOCKER)

    public void testGoogle(){

        driver.manage().window().maximize();
        driver.get("https://google.com");
    }

}
