package gettinstarted;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.BrowserType.LaunchOptions;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class LaunchBrowserDemo {
	public static void main(String[] args) 
	{
		Playwright pw=Playwright.create();
		BrowserType browserType=pw.chromium();
		//Browser br=browser.launch();
		Browser br=browserType.launch(new BrowserType.LaunchOptions().setHeadless(false).setChannel("msedge"));
		Page page=br.newPage();
		page.navigate("https://www.eclipse.org");
		String urltittle=page.title();
	   System.out.println("Title of the page"+urltittle);
	   page.close();
	   pw.close();
	   br.close();
	   //browserType.close();
	}

}
