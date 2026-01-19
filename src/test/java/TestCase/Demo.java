package TestCase;

import com.example.Browser.Browser;
import com.example.Pages.Home;
import com.example.Pages.Item;
import com.example.Pages.Search;

public class Demo {

    public static void main(String[] args) {
        Home homePage = new Home();
        Search searchPage = new Search();
        Item itemPage = new Item();
        Browser.openBrowser();
        Browser.navigate("Smartbazaar - Home");
        homePage.handlePopUp();
        homePage.searchItem("rice");
        searchPage.seachItems();
        itemPage.printItem();
        Browser.closeBrowser();
    }
}