package rahulshettyacademy.tests;

import java.io.IOException;
import java.util.List;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import rahulshettyacademy.TestComponents.BaseTest;
import rahulshettyacademy.pageobjects.CartPage;
import rahulshettyacademy.pageobjects.CheckoutPage;
import rahulshettyacademy.pageobjects.ConfirmationPage;
import rahulshettyacademy.pageobjects.Landingpage;
import rahulshettyacademy.pageobjects.ProductCatalogue;

public class SubmitOrderTest extends BaseTest {

	@Test
	public void SubmitOrder() throws IOException, InterruptedException {

		String productname="ZARA COAT 3";
		ProductCatalogue productcatalogue=landingpage.loginApplication("mshilpa@gmail.com", "Shilpa@123");
       List<WebElement>list=productcatalogue.getProductList();
       productcatalogue.addProductToCart(productname);
       CartPage cartpage=productcatalogue.goToCartPage();
       Boolean match=cartpage.VerifyProductDisplay(productname);
       Assert.assertTrue(match);
       CheckoutPage checkoutPage=cartpage.goToCheckout();
       checkoutPage.selectCountry("india"); 
       ConfirmationPage confirmationpage=checkoutPage.submitOrder();
       String confirmMessage=confirmationpage.getConfirmationMessage();
       Assert.assertTrue(confirmMessage.equalsIgnoreCase("THANKYOU FOR THE ORDER."));
       
	}

}
