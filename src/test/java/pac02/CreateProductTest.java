package pac02;

import org.testng.annotations.Test;

public class CreateProductTest {

	@Test
	public void CreateTest() {
		String URL = System.getProperty("url");
		String BROWSER = System.getProperty("browser");
		String USERNAME = System.getProperty("username");
		String PASSWORD = System.getProperty("password");
		
		System.out.println(URL);
		System.out.println(BROWSER);
		System.out.println(USERNAME);
		System.out.println(PASSWORD);

		System.out.println("Execute CreateProductTest ");
	}
	
	@Test
	public void ModifyCreateTest() {

		System.out.println("Execute ModifyCreateTest ");
	}
	
	
}