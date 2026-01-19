package msggroup.Learning_Selenium;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class SwitchToAlertCommand {

	public static void main(String[] args) throws InterruptedException {
		
		// im Chrome Browser existiert ein Anzeigefehler in der Art, dass Text,
		// der mit sendKeys in ein Alert geschrieben wird, nicht angezeigt wird
		// DER FIREFOX BROWSER HAT DIESES PROBLEM NICHT!!!!
		WebDriver driver = new FirefoxDriver();
		driver.get("https://the-internet.herokuapp.com/javascript_alerts");

		// OK Button
		
		// click on "Click for JS Prompt" button to open a alert box
		driver.findElement(By.xpath("//button[text()='Click for JS Prompt']")).click();

		Alert alert = driver.switchTo().alert();
		// enter test into text field "I am a JS prompt"
		alert.sendKeys("Max Mustermann");
		Thread.sleep(2000);
		// Text im Alert ausgeben
		System.out.println(alert.getText());
		// click on "Ok" button in the alert
		alert.accept();

		Thread.sleep(2000);

		
		// Cancel Button
		
		driver.findElement(By.xpath("//button[text()='Click for JS Prompt']")).click();

		alert = driver.switchTo().alert();
		alert.sendKeys("Emma Watson");
		Thread.sleep(2000);
		System.out.println(alert.getText());
		alert.dismiss();

		driver.quit();
	}

}
