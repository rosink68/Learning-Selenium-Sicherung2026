package msggroup.Learning_Selenium;

import java.time.Duration;
import com.google.common.base.Function;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.NoSuchElementException;


public class WaitsInSelenium {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		/**
		 * Implicit Wait
		 */
		
		// Implicit Wait <== auf jede Aktion auf der Seite wird 10 s gewartet, bevor ein TimeOut kommt
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://omayo.blogspot.com/");
		
		
		/**
		 * Explicit Wait
		 */
		
		// Explicit Wait <== Warten auf eine bestimmte Aktion
        driver.findElement(By.id("alert1")).click();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(500));
        // Warten bis der Hinweis/Alert angezeigt wird
        wait.until(ExpectedConditions.alertIsPresent());
        // mit dem Focus zum Alert/Hinweisdialog wechseln, um dort Aktionen ausführen zu können
        Alert alert = driver.switchTo().alert();
        System.out.println(alert.getText());
        // im Alert auf den OK-Button klicken
        alert.accept();
        // Text ins Text Area Field schreiben
        driver.findElement(By.id("ta1")).sendKeys("After closing alert ...");
		
        
        /**
         * Fluent Wait
         */
        
        // auf den Dropdown-Button klicken
        driver.findElement(By.className("dropbtn")).click();

        // Waiting 30 seconds for an element to be present on the page, checking
        // for its presence once every 5 seconds.
        // die NoSuchElementException wird für 50 sek ignoriert

        // PolloingTime:
        // beim WebDriverWait schaut der WebDriver standardmässig alle 0,5 sek nach,
        // ob das Element sichtbar bzw. die nächste Aktion ausführbar ist, wenn nicht werden wieder
        // 0,5 sek gewartet und wieder nachgeschaut
        // beim Fluentwait ist über polloingEvery die Zeit, in der der WebDriver nachschauen soll, einstellbar
        Wait<WebDriver> wait1 = new FluentWait<WebDriver>(driver)
                .withTimeout(Duration.ofSeconds(50))
                .pollingEvery(Duration.ofSeconds(5))
                .ignoring(NoSuchElementException.class);

        WebElement gmailOption = wait1.until(new Function<WebDriver, WebElement>() {
            public WebElement apply(WebDriver driver) {
                return driver.findElement(By.linkText("Gmail"));
            }
        });

        //gmailOption.click();

        
        /**
         * Thread.sleep <== nicht performant
         */
        
		WebElement multiSelectField = driver.findElement(By.id("multiselect1"));
		Select msSelect = new Select(multiSelectField);
		msSelect.selectByIndex(0);
		msSelect.selectByIndex(2);
		// wird genommen, um kurzzeitig auf etwas zu warten
		Thread.sleep(500);
		msSelect.deselectAll();
		Thread.sleep(500);

        
		driver.quit();
	}

}
