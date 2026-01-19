package com.example.Pages;

import com.example.Browser.Browser;
import com.example.Locators.HomePage;
import com.example.Locators.SearchPage;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class Home {
    HomePage homePageElements = new HomePage();
    SearchPage searchPageElements = new SearchPage();
    public void handlePopUp(){

        Browser.actions.moveToElement(homePageElements.popUp()).click().perform();
    }

    public void searchItem(String item){
        homePageElements.searchBar().sendKeys(item);
        homePageElements.searchButton().click();
        Browser.wait.until(ExpectedConditions.visibilityOf(searchPageElements.ulElemenent()));
    }
}
