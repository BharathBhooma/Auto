package utils;

import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;

public class selectcountry {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.edge.driver", "C:\\Users\\v-bbharath\\Downloads\\edgedriver_win64 (2)\\msedgedriver.exe");
		EdgeOptions options = new EdgeOptions();
		options.addArguments("--inprivate");
		EdgeDriver driver = new EdgeDriver(options);
		driver.manage().window().maximize();
		driver.get("file:///C:/Users/v-bbharath/Downloads/Failed_automated_test_report_20251118_012831.html");
		
		
	}

}
