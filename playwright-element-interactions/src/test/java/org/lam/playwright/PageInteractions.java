package org.lam.playwright;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class PageInteractions {

    @Test
    void shouldSearchByKeyword() {
        // instances creation
        Playwright playwright = Playwright.create();
        // set headless mode as false to launch the browser window
        BrowserType.LaunchOptions launchOptions = new BrowserType.LaunchOptions();
        launchOptions.headless = false;
        Browser browser = playwright.chromium().launch(launchOptions);
        Page page = browser.newPage();

        // launching the web page
        page.navigate("https://practicesoftwaretesting.com/");

        // interacting with web elements
        page.locator("[placeholder=Search]").fill("Pliers");
        page.locator("button:has-text('Search')").click();
        int searchResults = page.locator(".card").count();

        // assert the expected condition
        Assertions.assertTrue(searchResults > 0);

        // tear down
        browser.close();
        playwright.close();
    }
}
