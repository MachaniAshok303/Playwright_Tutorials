package gettinstarted;

import java.util.regex.Pattern;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.microsoft.playwright.*;
import com.microsoft.playwright.assertions.PlaywrightAssertions;

@Test
public class demo2_LoginLogout_TestNG {
	
  public void TestNGLoginLogout() {
    Playwright playwright = null;
    Browser browser = null;
    Page pg = null;

    try {
      // Initialize Playwright and launch browser
      playwright = Playwright.create();
      browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(3000));

      // Create context and page
      BrowserContext context = browser.newContext();
      pg = context.newPage();

      // Navigate to the website
      pg.navigate("https://freelance-learn-automation.vercel.app/login");

      // Print title
      String title = pg.title();
      System.out.println("Page Title: " + title);
      Assert.assertTrue(pg.title().contains("Learn Automation Courses"));

      // Fill login fields
      pg.getByPlaceholder("Enter Email").fill("admin@email.com");
      pg.getByPlaceholder("Enter Password").fill("admin@123");

      // Click on Sign in
      pg.locator("xpath=//button[text()='Sign in']").click();
      String TitleafteLogin=pg.title();
      System.out.println("TitleafteLogin:-"+TitleafteLogin);
      //PlaywrightAssertions.assertThat(pg.locator(".welcomeMessage")).containsText("Welcome");
      
      //in testng  using Assertions
    Assert.assertTrue(pg.title().contains(".welcomeMessage"));
      
      pg.getByAltText("menu").click();
      pg.getByText("Sign out").click();
      System.out.println("Susccessfully Logged out");
      PlaywrightAssertions.assertThat(pg).hasURL(Pattern.compile("login"));
      Assert.assertEquals("https://freelance-learn-automation.vercel.app/login", "login");
      
      pg.getByText("Sign in").last().click();
      
      // Wait for UI update or result
      pg.waitForTimeout(3000);

    } finally {
      // Cleanup resources
      if (pg != null) {
        pg.close();
      }
      if (browser != null) {
        browser.close();
      }
      if (playwright != null) {
        playwright.close();
      }
    }
  }
}
