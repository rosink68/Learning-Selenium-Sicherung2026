package msggroup.Learning_Selenium;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetWindowHandleCommand1 {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://omayo.blogspot.com/");
		
		// getWindowHandle - gets the window handle of the current window
		// return a string of alphanumeric window handle
		String handle = driver.getWindowHandle();
		System.out.println("Handle of Window1:" + handle);
		
		// click on "SeleniumTutorial" link to open a new window
		driver.findElement(By.linkText("SeleniumTutorial")).click();
		
		// getWindowHandles - gets the window handles of all the current windows
		// return a set of window handle
		Set<String> handles = driver.getWindowHandles();
		System.out.println("Handles of all windows: " + handles);

		driver.quit();
	}

}
