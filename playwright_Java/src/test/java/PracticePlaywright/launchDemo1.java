package PracticePlaywright;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.assertions.PlaywrightAssertions;

public class launchDemo1 {
	public static void main(String[] args) {
		
		Browser Br=Playwright.create().chromium().launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(3000));
		Page page=Br.newPage();
		page.navigate("https://practicetestautomation.com/practice-test-login/");
		page.pause();
		String pageheader=page.title();
		System.out.println(pageheader);
		PlaywrightAssertions.assertThat(page).hasTitle("Test Login | Practice Test Automation");
		Br.close();
		page.close();
		
		
	}

}
