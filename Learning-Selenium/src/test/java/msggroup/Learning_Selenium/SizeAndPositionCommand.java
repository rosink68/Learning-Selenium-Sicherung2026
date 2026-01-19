package msggroup.Learning_Selenium;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SizeAndPositionCommand {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://omayo.blogspot.com/");

		// Dimension for current window
		Dimension d = driver.manage().window().getSize();
		// (1051, 798) <== 1051 - width, 798 - height
		System.out.println(d);
		
		// resize current browser to set the dimension/size
		Dimension d1 = new Dimension(500, 400);
		driver.manage().window().setSize(d1);
		Thread.sleep(2000);
		
		// maximize the current browser
		driver.manage().window().maximize();
		Thread.sleep(2000);
		
		// minimize the current browser
		driver.manage().window().minimize();
		Thread.sleep(2000);
		
		// set position for current browser
		// Parameter: 1. x-Koordinate; 2. y-Koordinate
		Point p = new Point(200, 100);
		driver.manage().window().setPosition(p);
		
		driver.quit();
	}

}
