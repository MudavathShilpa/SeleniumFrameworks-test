package rahulshettyacademy.tests;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;
import rahulshettyacademy.pageobjects.Landingpage;

public class StandAlonetTest {

	public static void main(String[] args) {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(5));

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://rahulshettyacademy.com/client/#/auth/login");
        Landingpage landingpage=new Landingpage(driver);
        landingpage.goTo();
        landingpage.loginApplication("mshilpa@gmail.com", "Shilpa@123");
		driver.findElement(By.id("userEmail")).sendKeys("mshilpa@gmail.com");
		driver.findElement(By.id("userPassword")).sendKeys("Shilpa@123");
		driver.findElement(By.id("login")).click();

		List<WebElement> Products = driver.findElements(By.cssSelector(".mb-3"));

		// filter ZARA COAT 3
		WebElement prod = Products.stream()
				.filter(Product -> Product.findElement(By.cssSelector("b")).getText().equals("ZARA COAT 3"))
				.findFirst().orElse(null);
		
	   wait.until(
		    ExpectedConditions.elementToBeClickable(By.xpath("//button[contains(text(),'Add To Cart')]"))
		);

		prod.findElement(By.xpath("//button[normalize-space(.)='Add To Cart']")).click();
	}
}
