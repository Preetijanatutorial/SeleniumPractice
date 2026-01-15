package seleniumsessions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;

public class BrowserUtil {

	
		
			WebDriver driver;

			public WebDriver initDriver(String browserName) {
				System.out.println("browser name: " + browserName);

				switch (browserName.trim().toLowerCase()) {
				case "chrome":
					driver = new ChromeDriver();
					break;
				case "firefox":
					driver = new FirefoxDriver();
					break;
				case "edge":
					driver = new EdgeDriver();
					break;
				case "safari":
					driver = new SafariDriver();
					break;
				default:
					System.out.println("Plz enter valid browser name...");
					break;
				}

				return driver;
			}

			public void launchURL(String url) {
				driver.get(url);
			}

			public String getPageTitle() {
				return driver.getTitle();
			}

			public String getPageURL() {
				return driver.getCurrentUrl();
			}

			public void quitBrowser() {
				driver.quit();

	}

}
