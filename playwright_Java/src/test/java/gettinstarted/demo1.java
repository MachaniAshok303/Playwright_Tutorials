package gettinstarted;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class demo1 {
	public static void main(String[] args) {
		Playwright pw=Playwright.create();
		BrowserType browsertype=pw.chromium();
		//BrowserType browsertype=pw.firefox();
		//BrowserType browsertype=pw.webkit();
		Browser browser=browsertype.launch(new BrowserType.LaunchOptions().setHeadless(false).setChannel("chrome"));
		Page pg=browser.newPage();
		pg.navigate("https://playwright.dev/java/docs/intro");
		String title=pg.title();
		System.out.println("Tittle is "+title);
		pg.close();
		browser.close();
		pw.close();
		
		
		
		
	}
}
