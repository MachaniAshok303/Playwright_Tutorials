package gettinstarted;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.assertions.PlaywrightAssertions;

public class demo_2_Xpath {
	
	@SuppressWarnings("null")
	public static void main(String[] args)
	{
		Page pg = null;
		Browser browser = null;
		
		
			
		Playwright.create().chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
//		pg.navigate("https://www.instagram.com/?flo=true");
//
//		String Title=pg.title();
//		//System.out.println("Title Of the naviagted page:-"+Title);
//		PlaywrightAssertions.assertThat(pg).hasTitle("Login • Instagram");
//		
		pg.navigate("https://freelance-learn-automation.vercel.app/login");
		String Title2=pg.title();
		PlaywrightAssertions.assertThat(pg).hasTitle("Learn Automation Courses");
		
//		pg.locator("username").fill("ashokmachani303@gmail.com");
//		pg.locator("password").fill("Ashok@303#");
//		pg.waitForTimeout(3000);
		
		//pg.locator("#email1").fill("admin@Emial.com"); //directly by id attribute
		//pg.locator("xpath=//input[@name='email1']").fill("admin@Emial.com");//send data by Xpath
		//pg.locator("css=input[name='email1']").fill("admin@Emial.com"); //send data by using CSS
		pg.getByPlaceholder("Enter Email").fill("admin@Emial.com");// by using place holder attribute for Entry fields
		pg.getByPlaceholder("Enter Password").fill("admin@123");
		pg.locator("xpath=//button[text()='Sign in']").click();
		
		
     	
		pg.close();
		browser.close();
		
	   
		
	}

}
