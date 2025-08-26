package gettinstarted;

import java.nio.file.Path;
import java.nio.file.Paths;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class FileUpload1 {
	
	public static void main(String[] args) {
		Browser browser=Playwright.create().webkit().launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(2000));
		  // Create context and page
	      
	      
	      BrowserContext context = browser.newContext(
	    		    new Browser.NewContextOptions().setViewportSize(null)
	    		);
	    		Page page = context.newPage();
	      
	      page.navigate("https://the-internet.herokuapp.com/upload");
	      /*//Upload a single file :-
	      
	      //in java 11 it supports "Path.of"
	      // page.locator("#file-upload").setInputFiles(Path.of(System.getProperty("user.dir") + "/Images/ashok.jpeg"));
	  	 
	      //in java 8 it supports "Paths.get"
	      page.locator("#file-upload").setInputFiles(Paths.get(System.getProperty("user.dir") + "/Images/ashok.jpeg"));
	     
	      //Upload a Multiple file :-
	      Path [] inputfiles= {
	    		               Paths.get(System.getProperty("user.dir")+"/Images/ashok.jpeg"),
	    		               Paths.get(System.getProperty("User.dir")+"/Images/ashok1.jpeg")
	      					  };
	      page.locator("#file-upload").setInputFiles(inputfiles);*/
	    		  
	      //another way to upload a multiple file
	      
	      page.locator("#file-upload").setInputFiles(new Path[]
	    		  {
	    		    Paths.get(System.getProperty("user.dir") + "/Images/ashok.jpeg"),
	    		    //Paths.get(System.getProperty("user.dir") + "/Images/ashok1.jpeg")
	    		  }
	              );
	      //De-select file
	      page.locator("#file-upload").setInputFiles(new Path[0]);

	      
	      page.close();
	
	      }	
	}


