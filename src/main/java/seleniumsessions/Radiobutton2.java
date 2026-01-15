package seleniumsessions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Radiobutton2 {

	static WebDriver driver;
	
	public static void main(String[] args) throws InterruptedException {
		
		driver = new ChromeDriver();
		
		driver.get("https://demoqa.com/radio-button");
		
		driver.manage().window().maximize();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement yesLabel = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.cssSelector("label[for='yesRadio']"))
        );

        // Scroll to the element so no overlay blocks the click
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", yesLabel);

        // Small pause to stabilize layout
//        try { Thread.sleep(500); } catch (Exception e) {}

        // Click using JS to avoid intercept issues
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", yesLabel);

//        driver.quit();
			
	}

}