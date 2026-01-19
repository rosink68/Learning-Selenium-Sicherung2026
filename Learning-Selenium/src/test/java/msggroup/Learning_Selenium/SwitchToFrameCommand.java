package msggroup.Learning_Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SwitchToFrameCommand {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://omayo.blogspot.com/");
		String parentWindowHandle = driver.getWindowHandle();
		
		// click on "SeleniumTutorial" link to open a new window
		driver.findElement(By.linkText("SeleniumTutorial")).click();

		// "Java for Selenium" link is inside the iframe1 ==> first switch to iframe1
		driver.switchTo().frame("iframe1");
		driver.findElement(By.linkText("Java for Selenium")).click();
		
		// enter some text into text field 
		// the text area is on the main page ==> switch from iframe1 to default content
		driver.switchTo().defaultContent();		// you will go to main HTML of page
		// den 1. Tab wieder anzeigen <== Code von mir, der aber funktioniert
		driver.switchTo().window(parentWindowHandle);
		//driver.switchTo().parentFrame();		// you will go to iframeParent 
		driver.findElement(By.id("ta1")).sendKeys("Hello world!");
	}

}
