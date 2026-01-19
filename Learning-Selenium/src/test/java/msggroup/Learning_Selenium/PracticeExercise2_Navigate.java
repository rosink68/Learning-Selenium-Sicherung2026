package msggroup.Learning_Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class PracticeExercise2_Navigate {

	public static void main(String[] args) throws InterruptedException {
		
		int sleepTime = 2000;
		
		// Create a new Instance of Chrome driver (Launch Chrome browser)
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		// Launch the Website
		String baseUrl = "https://de.wikipedia.org/";
		driver.get(baseUrl);
		
		Thread.sleep(sleepTime);
		
		// Click on Help link
		driver.findElement(By.linkText("Hilfe")).click();
		
		Thread.sleep(sleepTime);
		
		// Come back to "Home" page 
		driver.navigate().back();
		
		Thread.sleep(sleepTime);
		
		// Go forward to "Help" page 
		driver.navigate().forward();
		
		Thread.sleep(sleepTime);
		
		// Come back to "Home" page 
		driver.navigate().to(baseUrl);
		
		Thread.sleep(sleepTime);
		
		// Refresh the browser 
		driver.navigate().refresh();
		
		Thread.sleep(sleepTime);
		
		driver.quit();
	}
}
