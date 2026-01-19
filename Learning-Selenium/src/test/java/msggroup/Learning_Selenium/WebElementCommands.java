package msggroup.Learning_Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebElementCommands {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://omayo.blogspot.com/");
	
		// getText()
		System.out.println(driver.findElement(By.cssSelector("div[id='Text1'] div[class='widget-content']")).getText());
		
		// getTagName()
		WebElement button2 = driver.findElement(By.id("but2"));
		System.out.println(button2.getTagName());

		// getCssValue() - ermittelt den Wert eines CSS-Values
		// Ausgabe: rgba(76, 175, 80, 1) <== grün
		System.out.println(driver.findElement(By.xpath("//button[text()='Dropdown']")).getCssValue("background-color"));

		WebElement table1 = driver.findElement(By.id("table1"));
		// Ausgabe: 1.6px 1.6px
		System.out.println(table1.getCssValue("border-spacing"));
		// Ausgabe: rgb(128, 128, 128) <== grau
		System.out.println(table1.getCssValue("border-color"));
		
		// getDomAttribute() - ermittelt den Wert eines Attributes
		// Ausgabe: gender
		System.out.println(driver.findElement(By.id("radio1")).getDomAttribute("name"));
		
		// Unterschied getDomAttribute und getDomProperty
		// getDomAttribute: Ruft speziell den Attributwert ab, wie er im HTML-Markup definiert ist. 
		// getDomProperty: Ruft den aktuellen Wert der Eigenschaft aus dem DOM ab (dynamischer Laufzeitwert)
		WebElement textArea = driver.findElement(By.id("ta1"));
		textArea.sendKeys("Hello World!");
		// Ausgabe: <== keine
		System.out.println(textArea.getDomAttribute("value"));
		// Ausgabe: Hello World!
		System.out.println(textArea.getDomProperty("value"));
		
		// getSize() - ermittelt die Dimension (Breite und Höhe) eines Elements
		Dimension dimension = textArea.getSize();
		System.out.println("Dimision of testarea field: " + dimension);
		System.out.println("Width with constant: " + dimension.width);
		System.out.println("Height with constant: " + dimension.height);
		System.out.println("Width with method: " + dimension.getWidth());
		System.out.println("Height with method: " + dimension.getHeight());
		
		// getLocation of Button2
		Point location = button2.getLocation();
		System.out.println("Location of the Button2: " + location);
		System.out.println("X coordinate: " + location.getX());
		System.out.println("Y coordinate: " + location.getY());
		
		driver.quit();

	}

}
