package utils;

import driver.DriverManager;
import io.qameta.allure.Allure;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;


public class Action {
    public static void takeScreenshot(String fileName)   {
         WaitUtils.waitForPageLoad();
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
}
