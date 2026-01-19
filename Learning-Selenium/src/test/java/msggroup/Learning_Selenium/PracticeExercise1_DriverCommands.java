package msggroup.Learning_Selenium;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class PracticeExercise1_DriverCommands {

	public static void main(String[] args) {
		
		// Create a new instance of Chrome driver (Launch Chrome browser)
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		// Launch website "The economist"
		String url = "https://www.economist.com/";
		driver.get(url);
		
		// determining the title and length of website and print it on console 
		String title = driver.getTitle();
		int lenghtTitel = title.length();
		System.out.println("Title of page is: " + title);
		System.out.println("Lenght of the title is: " + lenghtTitel);
		System.out.println("-----------------------------");
		
		// determining the current url of website  		
		String currentUrl = driver.getCurrentUrl();
		System.out.println(currentUrl);
		if (currentUrl.equals(url)) {
			System.out.println("Verification successful - Correct url is opened.");
		} else {
			System.out.println("Verification failed - an incorrect url is opened.");
			System.out.println("Actual url is: " + currentUrl);			
		}
		System.out.println("-----------------------------");


		// determining the length of page source and print it on console 
		String pageSource = driver.getPageSource();
		int lenghtSource = pageSource.length();
		System.out.println("Total lenght of the page source is " + lenghtSource + " characters");
		System.out.println("-----------------------------");
		
		driver.quit();
	}
}
