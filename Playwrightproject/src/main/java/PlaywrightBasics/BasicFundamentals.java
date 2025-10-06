package PlaywrightBasics;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.assertions.PlaywrightAssertions;

import java.util.regex.Pattern;

public class BasicFundamentals {
    public static void main(String[] args) {
        Playwright playwright = Playwright.create();
        Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        Page page = browser.newPage();
        page.navigate("https://freelance-learn-automation.vercel.app/login");
        String title = page.title();
        System.out.println("Title : "+title);
        String url = page.url();
        System.out.println("url i : "+url);
        page.locator("#email1").fill("mansibhoir16@gmail.com");
        page.locator("#password1").fill("Scooby@16");
        page.locator("xpath=//button[@type='submit']").click();
        PlaywrightAssertions.assertThat(page).hasURL(Pattern.compile("login"));
        browser.close();
        playwright.close();
    }
}
