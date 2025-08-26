package gettinstarted;



import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class AutoSuggestion {
public static void main(String[] args) {
	
	Browser Browser=Playwright.create().chromium().launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(200));
	Page page=Browser.newPage();
	page.navigate("https://www.google.com/");
	page.locator("xpath=//textarea[@title='Search']").fill("Ashok");
	Locator SuggestionList=page.locator("xpath=//ul[@role='listbox']/li");
	System.out.println(SuggestionList.count());
//	for(int i=0;i<SuggestionList.count();i++)
//	{
//		String text=SuggestionList.nth(i).innerText();
//		System.out.println(text);
//	}
	
	//if you want to particular Suggestion list for eg:-ashoka chakra
	
	for(int i=0;i<=SuggestionList.count();i++)
	{
		String text=SuggestionList.nth(i).innerText();
		if(text.contains(" Nagar"))
		{
			SuggestionList.click();
			break;
		}
		
	}
	page.close();
	Browser.close();
	
	
}
}
