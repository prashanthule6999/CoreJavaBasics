package TestNG;

import static org.testng.Assert.assertTrue;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Mobile {

	@Test
	public void androidsamsung() {
		System.out.println("Samsung");
	}

	@Parameters({ "username" })
	@Test(groups = { "Smoke" }, dependsOnMethods = { "iosiPhone" })
	public void androidnokia(String username) {
		System.out.println(username);
		System.out.println("Nokia");
		
	}

	@BeforeClass
	public void beforeClass() {
		System.out.println("I am Before Class");
	}

	@AfterClass
	public void afterClass() {
		System.out.println("I am After Class");
	}

	@Test(groups = { "Smoke" })
	public void iosiPhone() {
		System.out.println("iPhone");
	}

	@Test
	public void androidonePlus() {
		System.out.println("onePlus");
	}

	@BeforeMethod
	public void beforeMethod() {
		System.out.println("I am before method");
	}

	@AfterMethod
	public void afterMethod() {
		System.out.println("I am after method");
	}

}
