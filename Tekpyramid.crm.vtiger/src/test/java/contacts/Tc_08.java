package contacts;

import org.testng.annotations.Test;

public class Tc_08 {

	@Test(groups="smoke")
	public void m1() {

		String URL = System.getProperty("url");
		String BROWSER = System.getProperty("browser");
		String USERNAME = System.getProperty("username");
		String PASSWORD = System.getProperty("password");
		System.out.println(URL);
		System.out.println(BROWSER);
		System.out.println(USERNAME);
		System.out.println(PASSWORD);
		System.out.println("Execute M1");
	}
}
