package Components;

import java.time.Duration;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Standalone {

public static void main(String[] args) throws InterruptedException {
    WebDriverManager.chromedriver().setup();
    WebDriver driver = new ChromeDriver();
    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    String produtName = "ZARA COAT 3";
    String mail = "reshmaacademy@gmail.com";
    String Password =;
    driver.get("https://rahulshettyacademy.com/client");
    driver.manage().window().maximize();
    WebDriverWait w = new WebDriverWait(driver,Duration.ofSeconds(10));
    driver.findElement(By.id("userEmail")).sendKeys(mail);
    driver.findElement(By.id("userPassword")).sendKeys(Password);
    driver.findElement(By.xpath("//input[@type='submit']")).click();
    List<WebElement> products =driver.findElements(By.cssSelector(".mb-3"));
    WebElement prod = products.stream().filter(items->
    items.findElement(By.cssSelector("b")).getText().equals(produtName)).findFirst().orElse(null);
    prod.findElement(By.xpath("//div/button[@class='btn w-10 rounded']")).click();
    //prod.findElement(By.cssSelector(".card-body button:last-of-type")).click();
    w.until(ExpectedConditions.invisibilityOf(driver.findElement(By.cssSelector(".ng-animating"))));
    driver.findElement(By.cssSelector("[routerlink*='cart']")).click();
    List<WebElement> cartItems = driver.findElements(By.cssSelector(".cartSection h3"));
    Boolean match = cartItems.stream().anyMatch(cartProduct-> cartProduct.getText().equalsIgnoreCase(produtName));
    Assert.assertTrue(match);
    //w.until(ExpectedConditions.invisibilityOf(driver.findElement(By.cssSelector(".ng-animating"))));
    //w.until(ExpectedConditions.elementToBeClickable(By.cssSelector(".totalRow button"))).click();
    //driver.findElement(By.xpath("//li[@class='totalRow']/button")).click();
    //driver.findElement(By.cssSelector(".totalRow button")).click();
    //driver.findElement(By.xpath("//li[@class='totalRow']/button"));
    WebElement button = driver.findElement(By.xpath("//li[@class='totalRow']/button"));
    ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", button);
    Thread.sleep(500); // Let the scroll settle
    button.click();
    //driver.findElement(By.cssSelector(".totalRow button")).click();
    driver.findElement(By.cssSelector("input[Placeholder='Select Country']")).sendKeys("Ind");
    Thread.sleep(3000);
    List<WebElement> autoSuggest = driver.findElements(By.xpath("//div[@class='form-group']/section/button/span"));
    for(WebElement option:autoSuggest)
    {
      if(option.getText().contains("India"))
      {
          option.click();
        break;
      }
    }
    Thread.sleep(5000);
    //w.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".ta-results")));
    //driver.findElement(By.xpath("(//button[contains(@class,'ta-item')])[2]")).click();
    driver.findElement(By.cssSelector(".action__submit")).click();
    String confirmMessage = driver.findElement(By.cssSelector(".hero-primary")).getText();
    Assert.assertTrue(confirmMessage.equalsIgnoreCase("Thankyou for the order."));

  }

}
 