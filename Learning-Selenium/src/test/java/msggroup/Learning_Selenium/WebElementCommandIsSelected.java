package msggroup.Learning_Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebElementCommandIsSelected {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://omayo.blogspot.com/");

		WebElement checkbox1 = driver.findElement(By.id("checkbox1"));
		WebElement checkbox2 = driver.findElement(By.id("checkbox2"));
		
		// check if "Orange" checkbox is selected
		boolean isCheckbox1Selected = checkbox1.isSelected();
		System.out.println(isCheckbox1Selected);
		
		// check if "Blue" checkbox is selected
		boolean isCheckbox2Selected = checkbox2.isSelected();
		System.out.println(isCheckbox2Selected);
		
		checkbox2.click();
		
		System.out.println(checkbox2.isSelected());
		
		//Thread.sleep(3000);
		
		driver.quit();

	}

}
