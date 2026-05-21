package base;

import driver.DriverManager;
import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import utils.Action;

public class BaseTest {
    protected WebDriver driver;

    @Parameters("browser")
    @BeforeClass
    public void setup(String browser){
        DriverManager.initiateDriver(browser);
        driver = DriverManager.getDriver();
    }

    @AfterMethod
    public void takeScreenshot(ITestResult result){
        Action.takeScreenshot(result.getName());
    }

    @AfterClass
    public void tearDown(){
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        DriverManager.quitDriver();
    }
}
