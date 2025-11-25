package org.lam.playwright;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class GetPageTitleTest {

    @Test
    void getPageTitle() {
        // create a Playwright object
        Playwright playwright = Playwright.create();
        // set headless mode as false to launch the browser window
        BrowserType.LaunchOptions launchOptions = new BrowserType.LaunchOptions();
        launchOptions.headless = false;
        // launch a new Browser instance with launchOptions
        Browser browser = playwright.chromium().launch(launchOptions);
        // create a new Page
        Page page = browser.newPage();
        // navigate to the website
        page.navigate("https://practicesoftwaretesting.com/");
        // get the title of the page
        String pageTitle = page.title();

        Assertions.assertTrue(pageTitle.contains("Practice Software Testing"));

        browser.close();
        playwright.close();
    }
}
