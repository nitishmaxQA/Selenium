package driver;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;

public class DriverManager {
    private static   final ThreadLocal<WebDriver> driver = new ThreadLocal<>();  //parellal test

    public static  WebDriver initiateDriver(String browser){

        if (driver.get()==null){
            WebDriver webDriver;
            if(browser.equalsIgnoreCase("chrome")){
                webDriver = new ChromeDriver();
            } else if (browser.equalsIgnoreCase("firefox")) {
                webDriver = new FirefoxDriver();
            } else if (browser.equalsIgnoreCase("safari")) {
                webDriver = new SafariDriver();
            } else {
                throw new IllegalArgumentException(
                        "invalid browser, please check testNG.xml file suite");
            }
            driver.set(webDriver);
        }

        return  getDriver();
    }

    public static  WebDriver getDriver() {
        return driver.get();
    }

    public static void quitDriver(){
        if (driver.get()!=null) {
            driver.get().quit();
            driver.remove();
        }
    }
}
