package msggroup.Learning_Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebElementCommandIsDisplayed {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://omayo.blogspot.com/");

		WebElement hiddenButton = driver.findElement(By.id("hbutton"));
	
		boolean status;
		
		// check if button is displayed
		status = hiddenButton.isDisplayed();
		System.out.println("Is the button displayed? : " + status);
		
		System.out.println("----------------------------");
		
		// check if button is present in the DOM
		// In allen WebElemente schauen, ob es ein mit der id="hbutton" gibt
		// d.h. wir checken, ob es ein Element mit der id="hbutton" in der Liste der Elemente gibt
		// Ausgabe: true, d.h. es gibt das Element, aber es wird nicht auf der UI angezeigt
		System.out.println(driver.findElements(By.id("hbutton")).size() > 0);
		
		// Größe der versteckten Buttons ausgeben
		// Ausgabe: (96, 21)
		System.out.println(hiddenButton.getSize());
		
		//Thread.sleep(3000);
		
		driver.quit();

	}

}
