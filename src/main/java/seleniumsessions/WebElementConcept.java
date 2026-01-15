package seleniumsessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebElementConcept {

	static WebDriver driver;

	public static void main(String[] args) {

		driver = new ChromeDriver();

		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");

//		 Approach 1
//		driver.findElement(By.id("input-email")).sendKeys("tom@gmail.com");
//		driver.findElement(By.id("input-password")).sendKeys("123456");

		// Approach 2
//		WebElement email = driver.findElement(By.id("input-email"));
//		email.sendKeys("tom@gmail.com");
//		WebElement password = driver.findElement(By.id("input-password"));
//		password.sendKeys("123456");

		// Approach 3: By locator
//		By emaild = By.id("input-email");
//		WebElement emailId_ele = driver.findElement(emaild);
//		emailId_ele.sendKeys("tom@gmail.com");
//		
//		By password = By.id("input-password");
//		WebElement password_ele = driver.findElement(password);
//		password_ele.sendKeys("123456");

		// Approach 4: By locator + generic method for WebElement
//		By emaiId = By.id("input-email");
//		By password = By.id("input-password");
//		
//		getElement(emaiId).sendKeys("tom@gmail.com");
//		getElement(password).sendKeys("123456");

		// Approach 5: By locator + generic method for WebElement + action
//		By emaiId = By.id("input-email");
//		By password = By.id("input-password");
//		
//		doSendkeys(emaiId, "tom@gmail.com");
//		doSendkeys(password, "123456");

		// Approach 6: By locator + generic method for WebElement + action in
		// ElementUtil class
		By emaiId = By.id("input-email");
		By password = By.id("input-password");
		By loginBtn = By.xpath("//input[@type='submit']");

		ElementUtil elUtil = new ElementUtil(driver);
		elUtil.doSendkeys(emaiId, "tom@gmail.com");
		elUtil.doSendkeys(password, "123456");
		elUtil.doClick(loginBtn);

	}


	public static WebElement getElement(By locator) {
		return driver.findElement(locator);
	}

	public static void doSendkeys(By locator, String value) {
		getElement(locator).sendKeys(value);
	}

}