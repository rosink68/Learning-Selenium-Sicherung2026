package msggroup.Learning_Selenium;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class WebElementCommandsDropDownAndMultiSelect {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://omayo.blogspot.com/");
		
		WebElement dropDownField = driver.findElement(By.id("drop1"));
		
		Select ddSelect = new Select(dropDownField);
		
		// selectByVisibleText - den Eintrag "doc3" aus dem DropDown selektieren
		ddSelect.selectByVisibleText("doc 3");
		Thread.sleep(300);

		// selectByIndex - der 1. Eintrag hat den Index = 0
		ddSelect.selectByIndex(0);
		Thread.sleep(500);
		
		// selectByValue - nimmt den Wert vom Attribut "value" aus dem <option>-Tag
		ddSelect.selectByValue("ghi");
		Thread.sleep(300);
		
		// getOptions() - gibt eine Liste von WebElementen zurück
		List<WebElement> options = ddSelect.getOptions();
		System.out.println(options.size());
		for (WebElement option : options) {
			System.out.println(option.getText());
		}
		// mit for-Schleife
		for (int i=0; i<options.size(); i++) {
			System.out.println(options.get(i).getText());
		}
		Thread.sleep(300);		
		
		System.out.println("-----------------------------------------");
		
		// Desection
		WebElement multiSelectField = driver.findElement(By.id("multiselect1"));
		Select msSelect = new Select(multiSelectField);
		
		// 1. alle Elemente des MultiSelectField selektieren
		List<WebElement> optionsMS = msSelect.getOptions();
		System.out.println(optionsMS.size());
		for (int i=0; i<optionsMS.size(); i++) {
			msSelect.selectByIndex(i);
		}
		Thread.sleep(500);

		msSelect.deselectByVisibleText("Volvo");
		Thread.sleep(500);
		msSelect.deselectByIndex(1);
		Thread.sleep(500);
		msSelect.deselectByValue("audix");
		Thread.sleep(1000);

		for (int i=0; i<optionsMS.size(); i++) {
			msSelect.selectByIndex(i);
		}
		Thread.sleep(500);
		msSelect.deselectAll();
		Thread.sleep(500);
		
		driver.quit();
	}

}
