package msggroup.Learning_Selenium;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetWindowHandleCommand2 {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://omayo.blogspot.com/");
		
		// click on "SeleniumTutorial" link to open a new window
		driver.findElement(By.linkText("SeleniumTutorial")).click();
		
		// getWindowHandles - gets the window handles of all the current windows
		// return a set of window handle
		Set<String> handles = driver.getWindowHandles();
		System.out.println("Handles of all windows: " + handles);

		// Get first window handle
		String firstWindowHandle = driver.getWindowHandle();
		System.out.println("Handle of first window: " + firstWindowHandle);
		
		// delete firstWindowHandle from set of handles
		handles.remove(firstWindowHandle);
		//System.out.println("Handles of all windows: " + handles);

		// iterate to next window handle
		String secondWndowHandle = handles.iterator().next();
		
		// switch to second window
		driver.switchTo().window(secondWndowHandle);
		System.out.println("Handle of second window: " + secondWndowHandle);
		
		driver.quit();
	}

}
