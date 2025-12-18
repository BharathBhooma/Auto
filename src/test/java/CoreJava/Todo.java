package CoreJava;

import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Todo {
  
	EdgeDriver driver;
	
	@BeforeTest
	
	public void To() {
		driver = new EdgeDriver();
		driver.get("https://to-do.office.com");
		driver.manage().window().maximize();
		// driver
		
		
		
		
	}
	
	@Test
	
	public void hh() {
		
	}
}

