package seleniumsessions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public class BasicAuthPopUp {

	public static void main(String[] args) {
		String username = "admin";
		String password = "admin";
		
		WebDriver driver = new ChromeDriver();
		
//		driver.get("https://the-internet.herokuapp.com/basic_auth");
		
//	    https://admin:admin@the-internet.herokuapp.com/basic_auth
		
		driver.get("https://"+ username + ":" + password + "@" + "the-internet.herokuapp.com/basic_auth");
		
		By msg = By.xpath("//p[contains(text(), 'Congratulations')]");
		WebElement msgEle = driver.findElement(msg);
		String successMsg = msgEle.getText();
		System.out.println(successMsg);
		
		if(successMsg.contains("Congratulations")) {
			System.out.println("Login success");
		}
		else {
			System.out.println("Login Fail");
		}

	}



}
