package gettinstarted;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.BrowserType.LaunchOptions;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.assertions.PlaywrightAssertions;

public class dropDown_RadioButton {
	public static void main(String[] args)
	{
		Browser Br=Playwright.create().chromium().launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(1000));
		Page page=Br.newPage();
		page.navigate("https://freelance-learn-automation.vercel.app/login");
		
//		Browser Browser=Playwright.create().chromium().launch();
//		Page pg=Browser.newPage();
//		pg.navigate("https://freelance-learn-automation.vercel.app/login");
		
		page.getByText("New user? Signup").click();
		PlaywrightAssertions.assertThat(page.locator(".submit-btn")).isDisabled();
		page.getByPlaceholder("Name").fill("Machani Ashok");
		page.locator("#email").fill("AshokUsha85@Yahoo.com");
		page.locator("#password").fill("rohit@45");
		
		//check box click and Validate is checked
		page.getByText("Testing").click();
		PlaywrightAssertions.assertThat(page.getByText("Testing")).isChecked();
		
		page.pause();
		//Radio Button click and Validate is checked
		page.locator("xpath=//input[@value='Female']").click();
		PlaywrightAssertions.assertThat(page.locator("xpath=//input[@value='Female']")).isChecked();
		
		//dropdwown Value
		page.locator("#state").selectOption("Andhra Pradesh");
		
		//Multiple DropDown
		String HobbiesValue[]= {"Swimming","Reading"};
		page.locator("#hobbies").selectOption(HobbiesValue);
		
		PlaywrightAssertions.assertThat(page.locator(".submit-btn")).isEnabled();
		page.locator(".submit-btn").click();
		page.close();
		Br.close();
	}
	

}
