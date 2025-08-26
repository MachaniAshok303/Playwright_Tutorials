package gettinstarted;

import org.testng.Assert;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class AlertPrompt {
	public static void main(String[] args) {
		Browser Browser=Playwright.create().firefox().launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(200));
		Page page=Browser.newPage();
		page.navigate("https://the-internet.herokuapp.com/javascript_alerts");
		page.onDialog(dailog->
		{
			String text=dailog.message();
			System.out.println(text);
			Assert.assertTrue(text.equals("I am a JS prompt"));
			//dailog.dismiss();
			dailog.accept("Sudeekhsa Sri");
			
		});
		page.locator("//button[normalize-space()='Click for JS Prompt']").click();	
		
		page.close();
		Browser.close();
	}

}
