package seleniumsessions;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class JSPopUpHandling {

	public static void main(String[] args) throws InterruptedException {

		// JS alerts:
		// 1. alert
		// 2. confirm
		// 3. prompt

		WebDriver driver = new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/javascript_alerts");
		
		driver.findElement(By.xpath("//button[text()='Click for JS Alert']")).click();
		
		Alert alert = driver.switchTo().alert();   // it focuses on alert popup
		
		String msg = alert.getText();
		System.out.println(msg);
		
		Thread.sleep(5000);
		alert.accept();  // it will click on Ok button of alert popup
		
		System.out.println(driver.findElement(By.xpath("//p[text()='You successfully clicked an alert']")).getText());
		
	driver.findElement(By.xpath("//button[text()='Click for JS Confirm']")).click();
	Thread.sleep(5000);
	alert.dismiss();
	
	
	driver.findElement(By.id("result")).getText();
	
	//Confirm confirm = driver.switchTo().confirm();
	
	//string msg = confirm.getText();
	//System.out.println(msg);		
		
	}

}