////package seleniumsessions;

//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.chrome.ChromeDriver;

//public class QuitVsClose {

	//public static void main(String[] args) {
		
		//WebDriver driver = new ChromeDriver();
	//driver.get("https://www.google.com");
		//String title = driver.getTitle();
		//System.out.println(title);
		//if (title.equals("Google")) {
			////System.out.println("Correct title --- PASS");
		//} else {
			//System.out.println("in correct title -- FAIL");
		//}
		
		//driver.quit();  // Session ID is null
//		driver.close();  // invalid Session ID
		
		//System.out.println(driver.getTitle());
		
	//}

//}
package seleniumsessions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class QuitVsClose {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
	driver.get("https://www.google.com");
		String title = driver.getTitle();
		System.out.println(title);
		if (title.equals("Google")) {
			System.out.println("Correct title --- PASS");
		} else {
			System.out.println("in correct title -- FAIL");
		}
		
		driver.quit();  // Session ID is null
//		driver.close();  // invalid Session ID
		
		System.out.println(driver.getTitle());
		
	}

}
