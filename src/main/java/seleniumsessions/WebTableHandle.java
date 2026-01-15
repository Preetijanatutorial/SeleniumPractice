package seleniumsessions;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebTableHandle {
	
	static WebDriver driver;

	public static void main(String[] args) {
		
		driver = new ChromeDriver();
		driver.get("https://cosmocode.io/automation-practice-webtable/");
		
//		List<WebElement> countryDetails = driver.findElements(By.xpath("//table[@id='countries']//tr//td/strong[text()='India']/parent::td/following-sibling::td"));
//		List<String> countryDetailsList = new ArrayList<String>();
//		for(WebElement e : countryDetails) {
//			String text = e.getText();
//			countryDetailsList.add(text);
//		} 
//		System.out.println(countryDetailsList);
		
//		driver.findElement(By.xpath("//table[@id='countries']//tr//td/strong[text()='India']/parent::td/preceding-sibling::td/input")).click();
		
		selectCountry("Zambia");
		
		System.out.println(getCountryDetails("India"));
	}
	
	public static List<String> getCountryDetails(String coutryName){
		System.out.println("Country details for " + coutryName);
		List<WebElement> countryDetails = driver.findElements(By.xpath("//table[@id='countries']//tr//td/strong[text()='" + coutryName + "']/parent::td/following-sibling::td"));
		List<String> countryDetailsList = new ArrayList<String>();
		for(WebElement e : countryDetails) {
			String text = e.getText();
			countryDetailsList.add(text);
		} 
		return countryDetailsList;
	}
	
	public static void selectCountry(String coutryName) {
		driver.findElement(By.xpath("//table[@id='countries']//tr//td/strong[text()='" + coutryName + "']/parent::td/preceding-sibling::td/input")).click();
//		driver.findElement(By.xpath("//table[@id='countries']//tr//td/strong[text()='India']/parent::td/preceding-sibling::td/input")).click();
	}

}
