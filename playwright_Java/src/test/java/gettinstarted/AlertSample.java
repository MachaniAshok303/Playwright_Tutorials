package gettinstarted;

import java.awt.Dialog;

import org.testng.Assert;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class AlertSample {
	public static void main(String[] args) {
		Browser Browser=Playwright.create().chromium().launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(200));
		Page page=Browser.newContext().newPage();
		page.navigate("https://the-internet.herokuapp.com/javascript_alerts");
		
		page.onDialog(dailog->{
			String msg=dailog.message();
		    System.out.println("Dailogue text is:- "+msg);
		    Assert.assertTrue(msg.contains("I am a JS Alert"));
		    dailog.accept();
			
		});
		page.locator("//button[normalize-space()='Click for JS Alert']").click();	
		
		page.close();
	
	
	}
	

}
