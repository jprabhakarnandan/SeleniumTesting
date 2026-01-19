package com.example.Locators;

import com.example.Browser.Browser;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;

public class SearchPage {
    public WebElement ulElemenent(){
        return Browser.driver.findElement(By.xpath("//*[@id=\"breadcrumbs\"]"));
    }


    public List<WebElement> itemList(){
        return Browser.driver.findElements(By.xpath("//*[@id=\"main\"]/ul/li"));
    }
}
