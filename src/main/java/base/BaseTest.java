package base;

import driver.DriverManager;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.annotations.*;
import utils.Action;


public class BaseTest {
    private static final Logger logger = LogManager.getLogger(BaseTest.class);
      protected WebDriver driver;

    @Parameters("browser")
    @BeforeMethod
  // public void setup(@Optional("safari") String browser){
       public void setup( String browser){
        logger.info("===== Test Started =====");
        driver = DriverManager.initiateDriver(browser);
    }


    @AfterMethod
    public void tearDown(ITestResult result){
        logger.info("===taking screenshot===");
        Action.takeScreenshot(result.getName());
        logger.info("===== Quitting Driver =====");
        DriverManager.quitDriver();
    }
}
