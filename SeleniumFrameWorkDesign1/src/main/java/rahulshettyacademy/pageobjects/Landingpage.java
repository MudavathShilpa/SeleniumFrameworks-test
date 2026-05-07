package rahulshettyacademy.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import rahulshettyacademy.AbstractComponents.AbstractComponent;

public class Landingpage extends AbstractComponent{

	WebDriver driver;
	
	public Landingpage(WebDriver driver) {
		//intialization construction building so that it will get execute before everything runs
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
		
	}
	//	WebElement userEmail=driver.findElement(By.id("userEmail"));
	//pagefactory this is to reduce the syntax of webelement initialization
	@FindBy(id="userEmail")
	WebElement userEmail; 
	@FindBy(id="userPassword")
	WebElement password;
	@FindBy(id="login")
	WebElement submit;
	public ProductCatalogue loginApplication(String email, String passwrd) {
		userEmail.sendKeys(email);
		password.sendKeys(passwrd);
		submit.click();
		return null;
	}
	
	public void goTo() {
		driver.get("https://rahulshettyacademy.com/client/#/auth/login");
	}
	

}
