package seleniumsessions;

public class AmazonTest {

	public static void main(String[] args) {
BrowserUtil browserUtil = new BrowserUtil();
		
		browserUtil.initDriver("chrome");
		
		browserUtil.launchURL("https://amazon.in");
		
		String title = browserUtil.getPageTitle();
		System.out.println("Title is: "+title);
		if(title.contains("Amazon")) {
			System.out.println("title pass");
		}
		else {
			System.out.println("title fail");
		}
		
		System.out.println(browserUtil.getPageURL());
		
		browserUtil.quitBrowser();
		

	}

}
