//package seleniumsessions;

//import org.openqa.selenium.By;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.chrome.ChromeDriver;

//public class RadioButton {
	
	//static WebDriver driver;

	//public static void main(String[] args) {
		
	//	driver = new ChromeDriver();
		
		//driver.get("https://demoqa.com/radio-button");
		//Boolean t1 = driver.findElement(By.id("yesRadio")).isSelected();
		//System.out.println(t1); // false
		
		//Boolean t2 = driver.findElement(By.id("yesRadio")).isDisplayed();
		//System.out.println(t2);  //false
		
		//Boolean t3 = driver.findElement(By.id("yesRadio")).isEnabled();
		//System.out.println(t3); //true
		
		//driver.findElement(By.id("yesRadio")).click();
		
		//Boolean t4 = driver.findElement(By.id("impressiveRadio")).isSelected();
		//System.out.println(t4); //false
		
		//Boolean t5 = driver.findElement(By.id("impressiveRadio")).isDisplayed();
		//System.out.println(t5); //false
		
		//Boolean t6 = driver.findElement(By.id("impressiveRadio")).isEnabled();
		//System.out.println(t6); //true
		
		//Boolean t7 = driver.findElement(By.id("noRadio")).isEnabled();
		//System.out.println(t7); //false
		
		

	//}

//}

package seleniumsessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class RadioButton {

	static WebDriver driver;
	
	public static void main(String[] args) {
		
		driver = new ChromeDriver();
		
		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/register");
		boolean isSelectFlag = driver.findElement(By.xpath("(//input[@type='radio'])[3]")).isSelected();
		System.out.println(isSelectFlag);  // true
		
		if(!isSelectFlag) {
			driver.findElement(By.xpath("(//input[@type='radio'])[3]")).click();
		}
		else {
			System.out.println("No radio is selected");
		}
			
	}

}


