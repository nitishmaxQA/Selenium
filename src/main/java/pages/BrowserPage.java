package pages;

import org.openqa.selenium.By;

public class BrowserPage {

    private static BrowserPage instance = new BrowserPage();
    public static By flipkartCrossButton = By.xpath("//span[@role='button']");
    public static By flipkartSearchBox =By.xpath("//input[@name='q']");
    public static By selectNetworkType = By.xpath("//div[normalize-space()='Network Type']");
    public static By selectNetworkType2 = By.xpath("//div[text() ='Network Type']");


    public static By select5G = By.xpath("//div[@title='5G']");
    public static By productList = By.xpath("//div[@class='RG5Slk'] ");



    public static By getCapitalCity = By.xpath("//tr[td[text()='Afghanistan']]/td[2]");

    public static By asianCountries = By.xpath("//li//a[text()='Asia']");




    public static BrowserPage getinstance() {

        return instance;


    }

}
