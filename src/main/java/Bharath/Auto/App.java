package Bharath.Auto;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

/**
 * Hello world!
 */

public class App {
    
       
        WebDriver driver = new EdgeDriver();
        @Test
        public void Test1() {
        	driver.navigate().to("www.google.com");
        }
        
       
    
}
