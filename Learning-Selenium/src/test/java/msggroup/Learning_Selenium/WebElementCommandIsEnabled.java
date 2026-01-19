package msggroup.Learning_Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebElementCommandIsEnabled {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://omayo.blogspot.com/");

		WebElement textField = driver.findElement(By.id("tb2"));
		WebElement button1 = driver.findElement(By.id("but1"));
		WebElement button2 = driver.findElement(By.id("but2"));
		
		boolean status;
		
		// check if text field is enabled
		status = textField.isEnabled();
		System.out.println("Is a text field enabled? : " + status);
		
		// check if button1 is enabled
		status = button1.isEnabled();
		System.out.println("Is a Button1 enabled? : " + status);

		// check if button2 is enabled
		status = button2.isEnabled();
		System.out.println("Is a Button2 enabled? : " + status);
		
		//Thread.sleep(3000);
		
		driver.quit();

	}

}
