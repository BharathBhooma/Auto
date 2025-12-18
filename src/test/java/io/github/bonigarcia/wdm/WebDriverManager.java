package io.github.bonigarcia.wdm;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

public class WebDriverManager {
	@Test
public void before() {
	

	 WebDriverManager.edgedriver().setup();

     // Initialize the WebDriver
     WebDriver driver = new EdgeDriver();
}

}
