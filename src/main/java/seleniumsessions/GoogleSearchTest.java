package seleniumsessions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class GoogleSearchTest {

	public static void main(String[] args) {
		// Creates new instance of ChromeDriver (launches Chrome browser)
				WebDriver driver = new ChromeDriver();
				
				// Navigates to Google's homepage using the URL
				driver.get("https://www.google.com");
				
				 // Prints the page title to console for verification
				System.out.println("Page title is : " + driver.getTitle());
				
				// Closes the browser and ends the WebDriver session
				driver.quit();

	}

}
