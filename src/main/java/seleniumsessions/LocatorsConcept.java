package seleniumsessions;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LocatorsConcept {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();

		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");

	//	 id
		driver.findElement(By.id("input-email")).sendKeys("jeevanesh@gmail.com");
		driver.findElement(By.id("input-password")).sendKeys("Test@1234");

		// name
//	driver.findElement(By.name("email")).sendKeys("xyz@test.com");
//	driver.findElement(By.name("password")).sendKeys("Test@1234");

		// class name
	//driver.findElement(By.className("img-responsive")).click();

		// css selector
		driver.findElement(By.cssSelector(".input-lg")).sendKeys("mobile");
	//	driver.findElement(By.cssSelector(".fa-search")).click();

//		driver.findElement(By.cssSelector("#input-email")).sendKeys("test@gmail.com");

		// linkText
//		driver.findElement(By.linkText("Forgotten Password")).click();

		// partial linkText
//		driver.findElement(By.partialLinkText("Password")).click();

		// tagName
//		String title = driver.findElement(By.tagName("h2")).getText();
//		System.out.println(title);
		//input[@id="input-email]
		// xpath
//		driver.findElement(By.xpath("//input[@id='input-email']")).sendKeys("jeevanesh25@gmail.com");
//		driver.findElement(By.xpath("//input[@type='password']")).sendKeys("Test@123");
//		driver.findElement(By.xpath("//input[@type='submit']")).click();
//
//		String header = driver.findElement(By.tagName("h2")).getText();
//		System.out.println(header);
//
//		if (header.equals("My Account")) {
//			System.out.println("Login Success");
//		} else {
//			System.out.println("Login Fail");
//		}
//		
		
		driver.get("https://amazon.in");
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		driver.findElement(By.xpath("//input[@type='text' and @id='twotabsearchtextbox']")).sendKeys("mobile");
		driver.findElement(By.cssSelector("#nav-search-submit-button")).click();
		
	}

}

