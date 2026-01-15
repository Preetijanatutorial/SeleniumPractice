package seleniumsessions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class WebDriverBasics {

	public static void main(String[] args) {
	//	WebDriver driver = new WebDriver();

			ChromeDriver driver = new ChromeDriver();
		  //  FirefoxDriver driver = new FirefoxDriver();
		   //  EdgeDriver driver = new Edgedriver();
		
		//	driver.get("https://www.opencart.com/index.php?route=cms/demo");

			String title = driver.getTitle();
			System.out.println(title);

			if (title.equals("OpenCart - Demo")) {
				System.out.println("Correct title --- PASS");
			} else {
				System.out.println("in correct title -- FAIL");
			}

			driver.quit();


	}

}
