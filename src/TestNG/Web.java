package TestNG;

import static org.testng.Assert.assertTrue;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class Web {

	@Test
	public void chrome() {
		System.out.println("Chrome");
	}

	@Test(groups = { "Smoke" }, enabled = false)
	public void iE() {
		System.out.println("IE");
	}

	@Test(dataProvider = "getData")
	public void opera(String fname, String lname) {
		System.out.println("First Name " + fname);
		System.out.println("Last Name " + lname);
		System.out.println("Opera");
		assertTrue(false);
	}

	@DataProvider
	public Object[][] getData() {
		Object[][] data = new Object[3][2];

		data[0][0] = "prhule";
		data[0][1] = "hule";

		data[1][0] = "rhule";
		data[1][1] = "hule";

		data[2][0] = "rohule";
		data[2][1] = "hule";

		return data;

	}

}
