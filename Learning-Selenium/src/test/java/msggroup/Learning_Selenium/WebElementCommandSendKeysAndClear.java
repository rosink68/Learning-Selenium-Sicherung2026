package msggroup.Learning_Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebElementCommandSendKeysAndClear {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://omayo.blogspot.com/");
		
		// click()
		WebElement element = driver.findElement(By.linkText("onlytestingblog"));
		element.click();
		
		// sendKeys()
		WebElement textBox = driver.findElement(By.id("text1"));
		textBox.sendKeys("Hallo Welt!");
		
		Thread.sleep(3000);
		
		// clear()
		textBox.clear();
	}

}
