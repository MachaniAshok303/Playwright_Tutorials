package PracticePlaywright;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class LaunchBrowser1 {
	public static void main(String[] args) {
		Playwright pw=Playwright.create();
		BrowserType browsertype=pw.webkit();
		Browser browser=browsertype.launch(new BrowserType.LaunchOptions().setHeadless(false));
		Page page=browser.newPage();
		page.navigate("https://playwright.dev/java/docs/browsers");
		String Title=page.title();
		System.out.println("Page Tile is:- "+Title);
		pw.close();
		browser.close();
		page.close();
		
		
	}

}
