package pac01;

import org.testng.annotations.Test;

public class CreateLeadTest {

	@Test
	public void Createlead() {

		String URL = System.getProperty("url");
		String BROWSER = System.getProperty("browser");
		String USERNAME = System.getProperty("username");
		String PASSWORD = System.getProperty("password");
		
		System.out.println(URL);
		System.out.println(BROWSER);
		System.out.println(USERNAME);
		System.out.println(PASSWORD);
		System.out.println("Execute Createlead");
	}

	@Test
	public void ModifyCreatelead() {

		System.out.println("Execute ModifyCreatelead");
	}

}