package msggroup.Learning_Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebElementCommandClickOrSubmit {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://tutorialsninja.com/demo/index.php?route=account/login");
		
		WebElement email = driver.findElement(By.id("input-email"));
		//email.sendKeys("selenium42");
		WebElement password = driver.findElement(By.id("input-password"));
		//password.sendKeys("R5vxI0j60");
		
		WebElement loginButton = driver.findElement(By.xpath("//input[@value='Login']"));
		//loginButton.click();
		// alternativ
		loginButton.submit();
		//email.submit();
		//password.submit();
		
		
		Thread.sleep(3000);
		
		driver.quit();

	}

}
