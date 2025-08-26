package gettinstarted;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.*;
import com.microsoft.playwright.options.AriaRole;

public class RecordCodegen_PlayWright {
	

	  public static void main(String[] args) {
	    try (Playwright playwright = Playwright.create()) {
	      Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions()
	        .setHeadless(true));
	      BrowserContext context = browser.newContext();
	      Page page = context.newPage();
	      page.navigate("https://freelance-learn-automation.vercel.app/login");
	      page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName("Sign In")).click();
	      page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Enter Email")).click();
	      page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Enter Email")).fill("admin@email.com");
	      page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Enter Password")).click();
	      page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Enter Password")).fill("admin@123");
	      page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Sign in")).click();
	      page.getByRole(AriaRole.IMG, new Page.GetByRoleOptions().setName("menu")).click();
	      assertThat(page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Sign out"))).isVisible();
	      page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Sign out")).click();
	      assertThat(page.locator("#root")).matchesAriaSnapshot("- img \"Login\"\n- heading \"Sign In\" [level=2]\n- textbox \"Enter Email\"\n- textbox \"Enter Password\"\n- button \"Sign in\"\n- link \"New user? Signup\":\n  - /url: /signup\n- heading \"Connect with us\" [level=2]\n- link:\n  - /url: https://youtube.com/MukeshOtwani\n  - img\n- link:\n  - /url: https://twitter.com/MukeshOtwani\n  - img\n- link:\n  - /url: https://www.linkedin.com/in/mukesh-otwani-93631b99/\n  - img\n- link:\n  - /url: https://www.facebook.com/groups/256655817858291\n  - img\n- link:\n  - /url: https://learn-automation/reddit\n  - img");
	    }
	  }
	}


