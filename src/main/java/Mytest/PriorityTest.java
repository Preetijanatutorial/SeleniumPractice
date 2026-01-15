package Mytest;

import org.testng.annotations.Test;

public class PriorityTest {
	
	@Test(priority = 3)
	public void searchTest() {
		System.out.println("Search test");
	}
	
	@Test(priority = 2)
	public void loginTest() {
		System.out.println("Login test");
	}
	
	@Test(priority = 1)
	public void registerTest() {
		System.out.println("Registration test");
	}
	
	@Test(priority = 4)
	public void bTest() {
		System.out.println("b test");
	}
	
	@Test(priority = 4)
	public void aTest() {
		System.out.println("a test");
	}
	
}
