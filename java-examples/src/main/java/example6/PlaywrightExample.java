package example6;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class PlaywrightExample {
    public static void main(String[] args) {
        // Initialize Playwright
        try (Playwright playwright = Playwright.create()) {
            // Launch a browser
            Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
            // Create a new page
            Page page = browser.newPage();
            // Navigate to a website
            page.navigate("https://webdriveruniversity.com/");
            // Print the title of the page
            System.out.println("Page title: " + page.title());
            //Close browser
            browser.close();
        }
    }
}
