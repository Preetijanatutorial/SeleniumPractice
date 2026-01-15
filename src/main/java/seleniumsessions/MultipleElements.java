package seleniumsessions;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class MultipleElements {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();

		driver.get("https://naveenautomationlabs.com/opencart/index.php?route=account/login");

		List<WebElement> links = driver.findElements(By.xpath("//a"));
		int totalLinks = links.size();
		System.out.println("links count = " + totalLinks);
		System.out.println(links.get(8).getText());

		int count = 0;
		for (int i = 0; i < totalLinks; i++) {
			String text = links.get(i).getText();
			if (text.length() != 0) {
				System.out.println(i + " = " + text);
				count++;
			}
		}

		
		System.out.println("==============================");
		
		// for each
		for (WebElement e : links) {
			String text = e.getText();

			if (text.length() != 0) {
				System.out.println(text);
			}
		}

	}

}
