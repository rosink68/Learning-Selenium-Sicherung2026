package msggroup.Learning_Selenium;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SeleniumConfig {

	public static void main(String[] args) {
		
		// Launch Chrome browser
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		// Navigate to website
		driver.get("https://de.wikipedia.org");
		
		// Locate element and click it
		//driver.findElement(By.id("searchButton")).click();
		
		//alle Links der Seite ausgeben
		List<WebElement> links = driver.findElements(By.tagName("a"));
		
		System.out.println(links.size());
		
		for(WebElement l : links) {
			System.out.println(l.getText());
		}
		
		// das Element mit dem Text mit dem xPath-Selektor "Geschichte" finden 
		WebElement historyElement = driver.findElement(By.xpath("//*[contains(text(), 'Gesch')]"));
		System.out.println(historyElement.getText());
		
		// das Element mit dem Text mit dem css-Selektor "Geschichte" finden 
		WebElement historyElement1 = driver.findElement(By.cssSelector("a[title='Portal:Geschichte']"));
		System.out.println(historyElement1.getText());
		
		driver.quit();
	}

}
