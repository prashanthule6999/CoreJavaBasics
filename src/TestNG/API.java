package TestNG;

import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class API {

	@Test
	public void mobileAPI() {
		System.out.println("mobileAPI");
	}

	@AfterSuite
	public void afterSuite() {
		System.out.println("I am After Suite");
	}

	@BeforeSuite
	public void beforeSuite() {
		System.out.println("I am Before Suite");
	}

	@AfterTest
	public void afterTest() {
		System.out.println("I am After Test");
	}

	@BeforeTest
	public void beforeTest() {
		System.out.println("I am Before Test");
	}

}
