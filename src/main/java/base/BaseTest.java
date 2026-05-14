package base;

import driver.DriverManager;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

public class BaseTest {
    protected WebDriver driver;

    @Parameters("browser")
    @BeforeClass
    public void setup(String browser){
        DriverManager.initiateDriver(browser);
        driver = DriverManager.getDriver();
    }


    @AfterClass
    public void tearDown(){
        DriverManager.quitDriver();
    }
}
