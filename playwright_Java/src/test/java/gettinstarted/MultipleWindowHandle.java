package gettinstarted;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class MultipleWindowHandle {
public static void main(String[] args) {
	Browser Browser=Playwright.create().chromium().launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(1000));
	BrowserContext context=Browser.newContext();
	Page page=context.newPage();
	page.navigate("https://freelance-learn-automation.vercel.app/login");
	 Page newPage=context.waitForPage(() ->
	 {
		 page.locator("//a[contains(@href,'facebook')]").first().click();
	 });
	 newPage.locator("xpath=//span[contains(text(),'Email address or phone number')]").fill("Ashok@gmail.com");
	 page.bringToFront();
	 newPage.bringToFront();
	
	 page.bringToFront();
	 newPage.bringToFront();
	 newPage.close();
	 page.close();
	 context.close();
	 Browser.close();
	 
	 
	
}
}
