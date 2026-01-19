package msggroup.Learning_Selenium;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
public class WebElementCommandFindElements {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://omayo.blogspot.com/");
	
		// Get a list of all links on the page by tagName
		List<WebElement> links = driver.findElements(By.tagName("a"));
		
		// size of list
		System.out.println(links.size());
		
		// print out list of links
		for (WebElement link : links) {
			System.out.println(link.getText());
		}
		
		driver.quit();

	}

}
