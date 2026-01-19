package com.example.Browser;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Browser {
    public static WebDriver driver;
    public static WebDriverWait wait;
    public static Actions actions;
    public static Select select;

    public static void openBrowser(){
        try {
            String browser = Utility.properties("browser");
            if (browser.equalsIgnoreCase("chrome")){
                driver = new ChromeDriver();
            }
            else {
                driver = new EdgeDriver();
            }
        } catch (Exception e) {
            System.out.println(e);
        }

    }

    public static void navigate(String title){
        try {
            driver.manage().window().maximize();
            driver.get(Utility.properties("url"));
            actions = new Actions(driver);
            wait = new WebDriverWait(driver, Duration.ofSeconds(30));
            wait.until(ExpectedConditions.titleIs(title));
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public static void closeBrowser(){
        driver.quit();
    }
    public static void main(String[] args) {
        openBrowser();
        closeBrowser();
    }
}