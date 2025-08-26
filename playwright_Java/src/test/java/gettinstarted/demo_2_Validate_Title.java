package gettinstarted;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.assertions.PlaywrightAssertions;

public class demo_2_Validate_Title {
	
	public static void main(String[] args)
	{
		Page pg = null;
		Browser browser = null;
		
		try 
		{
			
		Playwright.create().chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
		pg.navigate("https://www.instagram.com/?flo=true");

		String Title=pg.title();
		System.out.println("Title Of the naviagted page:-"+Title);
		PlaywrightAssertions.assertThat(pg).hasTitle("Login • Instagram");
		pg.waitForTimeout(3000);
		pg.locator("username").fill("ashokmachani303@gmail.com");
		
     	}
		finally 
		{
		pg.close();
		browser.close();
		
	   }
		
	}

}
