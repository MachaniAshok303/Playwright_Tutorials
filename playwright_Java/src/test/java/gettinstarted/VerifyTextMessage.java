package gettinstarted;

import java.util.regex.Pattern;

import org.testng.Assert;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.assertions.PlaywrightAssertions;

public class VerifyTextMessage {
	public static void main(String[] args) {
		Browser Browser=Playwright.create().chromium().launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(2000));
		Page Page=Browser.newPage();
		Page.navigate("https://freelance-learn-automation.vercel.app/login");
		
		Page.locator(".submit-btn").click();
		String Expected_Error_text="Email and Password is required";
		//First Validation by using TextContent method
		String Actual_Error_text=Page.locator(".errorMessage").textContent();
		System.out.println("Error message by using TextContent method:"+Actual_Error_text);
		//Test NG Validation
		//Exact text validation
		Assert.assertEquals(Expected_Error_text, Actual_Error_text);
		//Partial text validation
		Assert.assertTrue(Actual_Error_text.contains("Password is required"));
		
		//Playwright Assertion validation
		
		//Exact text validation
		PlaywrightAssertions.assertThat(Page.locator(".errorMessage")).containsText("Email and Password is required");
		//Partial text validation
		PlaywrightAssertions.assertThat(Page.locator(".errorMessage")).containsText(Pattern.compile("Password"));
		
		
		// secondValidation by using get inner text method
		String Actual_Error_text2=Page.locator(".errorMessage").innerText();
		System.out.println("Error message by using innertext method:"+Actual_Error_text2);
		Page.close();
		Browser.close();
		
		
	}

}
