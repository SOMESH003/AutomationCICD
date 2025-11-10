package RahulShettyAcademy.Tests;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.IRetryAnalyzer;
import org.testng.annotations.Test;



import RahulShettyAcademy.TestComponents.BaseTest;
import RahulShettyAcademy.TestComponents.Retry;
import RahulShettyAcademy.pageObject.CartPage;
import RahulShettyAcademy.pageObject.CheckoutPage;
import RahulShettyAcademy.pageObject.ConfirmationPage;
import RahulShettyAcademy.pageObject.ProductCatalogue;

public class ErrorValidationsTest extends BaseTest{
	
	
	
	@Test(groups = {"ErrorHandling"}, retryAnalyzer=Retry.class)
	public void LoginErrorValidation() throws InterruptedException, IOException {
		
		
		String productName = "ZARA COAT 3";		
		ProductCatalogue pc = lp.loginApplication("someshsunar3@gmail.com", "Zxcvbnm@123s");
//		System.out.println(lp.getErrorMsg());
//		Assert.assertEquals("Incorrect email or password.", lp.getErrorMsg());
		Assert.assertEquals("Incorrect email password.", lp.getErrorMsg());
		
	}
		
		

}
