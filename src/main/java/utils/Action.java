package utils;

import driver.DriverManager;
import io.qameta.allure.Allure;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.List;


public class Action {
    public static void takeScreenshot(String fileName)   {

        File source = ((TakesScreenshot) DriverManager.getDriver())
                .getScreenshotAs(OutputType.FILE);

        String browser = DriverManager.getDriver().getClass().getSimpleName();
        File destination = new File("screenshots/" + fileName + "_" + browser + ".png");

        try {


            Files.copy(source.toPath(), destination.toPath(), StandardCopyOption.REPLACE_EXISTING);
            Allure.addAttachment(fileName, "image/png", Files.newInputStream(destination.toPath()), "png");


            // Attach from the stable file, not the temp source

        } catch (IOException e) {
            System.err.println("Screenshot failed: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public static String getText(By locator) {

        return WaitUtils.waitForVisibility(locator).getText();
    }
    public static void click(By locator){
         WaitUtils.waitForClickability(locator).click();
    }

    public static void enterText(By locator, String text){
        WaitUtils.waitForVisibility(locator).sendKeys(text);
    }

    public static void pressEnter() {
        new Actions(DriverManager.getDriver())
                .sendKeys(Keys.ENTER)
                .perform();
    }

    public  static List<WebElement> findAllElements (By locator){
        WaitUtils.waitForVisibility(locator);
    return DriverManager.getDriver().findElements(locator);
    }
}
