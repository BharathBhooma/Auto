package Main;
import java.time.Duration;
import java.util.*;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class JavaMain {
	public static WebDriver driver;

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//String ProductName = "Zara Coat 3";
		driver = new EdgeDriver();
WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(5));

Landingpage lp=new Landingpage(driver);
lp.goTo();
lp.loginApplication("hosanna@gmail.com", "hari");

		

	}

}
