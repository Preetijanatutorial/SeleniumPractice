package seleniumsessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ActionsMoveToElement {

	static WebDriver driver;
	
	public static void main(String[] args) throws InterruptedException {
		
		driver = new ChromeDriver();
		
		driver.get("https://www.spicejet.com/");
		
		By parentMenu = By.xpath("//div[text()='SpiceClub']");
		By childMenu = By.xpath("//div[text()='Benefits']");
		
		Actions act = new Actions(driver);
		act.moveToElement(driver.findElement(parentMenu)).perform();
		Thread.sleep(2000);
		driver.findElement(childMenu).click();
		
		
	}

}