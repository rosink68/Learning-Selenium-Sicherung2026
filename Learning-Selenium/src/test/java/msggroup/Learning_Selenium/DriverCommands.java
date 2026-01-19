package msggroup.Learning_Selenium;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DriverCommands {

	public static void main(String[] args) {
		
		// Create a new Instance of Chrome driver (Launch Chrome browser)
		WebDriver driver = new ChromeDriver();
		
		// Launch the Website
		String baseUrl = "https://tutorialsninja.com/demo/";
		driver.get(baseUrl);

		// Get title of current page
		String title = driver.getTitle();
		System.out.println(title);
		
		// Get current Url
		String currentUrl = driver.getCurrentUrl();
		System.out.println(currentUrl);
		
		// Get page source of current page
		String pageSource = driver.getPageSource();
		System.out.println(pageSource);
		
		// close() 
		// - closes only a single window that is being accessed by the WebDriver instance currently
		// - closes the browser window without ending the session or killing the driver instance
		//driver.close();
		
		// quit() 
		// - closes all the windows that where opened by the WebDriver instance
		// - kills your session and the driver instance and of course closes the browser window
		driver.quit();
	}
}
