package seleniumsessions;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class JavaScriptExecutorConcept {

	static WebDriver driver;

	public static void main(String[] args) {

		driver = new ChromeDriver();

		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");

		// interface casting:
		JavascriptExecutor js = (JavascriptExecutor) driver;// casting
		String title = js.executeScript("return document.title;").toString();
		System.out.println("title is: " + title);
		
		String url = js.executeScript("return document.URL;").toString();
		System.out.println("url is: " + url);
		
		By contactUsLink = By.linkText("Contact Us");
		WebElement contactUsLinkEle = driver.findElement(contactUsLink);
		
//		contactUsLinkEle.click();
		
		By userName = By.id("input-email");
		WebElement userNameEle = driver.findElement(userName);
		
		// enter username using JavascriptExecutor
//		js.executeScript("arguments[0].value = 'test@gmail.com';", userNameEle);
		
		js.executeScript("arguments[0].scrollIntoView(true);", contactUsLinkEle);  // scroll to element
		js.executeScript("arguments[0].click();", contactUsLinkEle);  // click on element
		
		By yourName = By.id("input-name");
		WebElement yourNameEle = driver.findElement(yourName);
		
	}

}
