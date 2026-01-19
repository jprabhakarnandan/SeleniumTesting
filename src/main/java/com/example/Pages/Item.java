package com.example.Pages;

import com.example.Browser.Browser;
import com.example.Locators.ItemPage;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class Item {
    ItemPage itemPageElement = new ItemPage();
    public void printItem(){
        Browser.wait.until(ExpectedConditions.visibilityOf(itemPageElement.item()));
        System.out.println(new ItemPage().itemPrice().getText());
    }
}
