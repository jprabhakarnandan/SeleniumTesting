package com.example.Locators;

import com.example.Browser.Browser;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class HomePage {
    public WebElement popUp(){
        return Browser.driver.findElement(By.xpath("//*[@id=\"brave_popup_40336__step__0\"]/div[1]/div[1]/div/div/div[1]/div/div"));
    }

    public WebElement searchBar(){
        return Browser.driver.findElement(By.xpath("//*[@placeholder=\"Search\"]"));
    }

    public WebElement searchButton(){
        return Browser.driver.findElement(By.xpath("/html/body/div[1]/div[1]/div[2]/div[1]/div/div[2]/div/div[1]/div/form/div[2]"));
    }

}
