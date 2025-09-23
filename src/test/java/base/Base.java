package base;

import java.time.Duration;
import java.util.HashMap;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Base {
	
	protected static WebDriver driver;   // static
	 protected static WebDriverWait wait;
	    
	@BeforeSuite
	public void initializeDriver() {
	    // Setup ChromeDriver automatically using WebDriverManager
	    WebDriverManager.chromedriver().setup();

	    // Create ChromeOptions
	    ChromeOptions options = new ChromeOptions();
	    options.setBinary("C:\\Users\\HP\\Desktop\\selinium\\chrome for testing\\chrome-win64\\chrome.exe");


	    // Disable Chrome password manager leak detection popup (optional)
	    HashMap<String, Object> prefs = new HashMap<>();
	    prefs.put("profile.password_manager_leak_detection", false);
	    options.setExperimentalOption("prefs", prefs);

	    // Launch Chrome with options
	    driver = new ChromeDriver(options);
	    driver.manage().window().maximize();

	    // Explicit wait
	    wait = new WebDriverWait(driver, Duration.ofSeconds(15));
	}


   @AfterSuite
   public void tearDown() {
       System.out.println("Closing Browser...");
       if (driver != null) {
           driver.quit();
           driver = null;
       }
   }

}
