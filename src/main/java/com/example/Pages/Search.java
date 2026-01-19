package com.example.Pages;

import com.example.Browser.Browser;
import com.example.Locators.SearchPage;
import org.openqa.selenium.WebElement;

import java.util.List;
import java.util.ListIterator;

public class Search {
    SearchPage searchPage = new SearchPage();
    public void seachItems(){
        List<WebElement> items = searchPage.itemList();
        ListIterator<WebElement> iterator = items.listIterator();

        while (iterator.hasNext()){
            WebElement item = iterator.next();
            if (item.getText().contains("Telugu Foods Mamra/Pori/Puffed Rice (500g)")){
                Browser.actions.moveToElement(item).click().perform();
                break;
            }
        }
    }
}
