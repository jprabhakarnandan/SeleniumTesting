package com.example.Locators;

import com.example.Browser.Browser;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class ItemPage {
    public WebElement item(){
        return Browser.driver.findElement(By.xpath("//*[@id=\"primary\"]/div[1]/div[2]"));
    }

    public WebElement itemPrice(){
        return Browser.driver.findElement(By.xpath("//*[@id=\"primary\"]/div[1]/div[2]/div[2]/div[1]/p[1]"));
    }
}
