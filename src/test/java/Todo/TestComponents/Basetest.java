package Todo.TestComponents;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.bidi.module.Browser;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Basetest {
	public WebDriver driver;
	public void InitializeDriver() throws IOException {
		Properties prop = new Properties();
		FileInputStream fis = new FileInputStream(System.getProperty("user.dir")+"\\src\\test\\java\\Bharath\\resources\\GlobalData.properties");
		prop.load(fis);
		String browserName=prop.getProperty("browser");
		if(browserName.equalsIgnoreCase("Edge")){	
			//EdgeDriver driver;
			driver = new EdgeDriver();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			//driver.get("https://to-do.office.com/tasks/");
			driver.manage().window().maximize();
		
			
		}
		
		else if(browserName.equalsIgnoreCase("Chrome")) {
			
		
		}
	
		else if (browserName.equalsIgnoreCase("Firefox")) {
			
		}
		
		}
	public void homepage() {
		
	}
		

}
	
