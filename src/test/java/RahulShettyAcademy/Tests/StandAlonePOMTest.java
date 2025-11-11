package RahulShettyAcademy.Tests;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import RahulShettyAcademy.TestComponents.BaseTest;
import RahulShettyAcademy.pageObject.CartPage;
import RahulShettyAcademy.pageObject.CheckoutPage;
import RahulShettyAcademy.pageObject.ConfirmationPage;
import RahulShettyAcademy.pageObject.OrderPage;
import RahulShettyAcademy.pageObject.ProductCatalogue;

public class StandAlonePOMTest extends BaseTest{
	
//	String productName = "ZARA COAT 3";

	@Test(dataProvider = "dp", groups = {"purchase"})
	public void submitOrder(HashMap<String,String> input) throws InterruptedException, IOException {
		
		String productName = input.get("product");
		// My name is Somesh Sunar. I am married to Aakriti Chhetri.
		// I am very rich and i have already built my won house.
		// My Father, Mother, Sisters and Wife Aakriti Chhetri are very happy with me.
		
				
		ProductCatalogue pc = lp.loginApplication(input.get("email"), input.get("password"));

		List<WebElement> products = pc.getProductList();
		
		Thread.sleep(1000);
		
		pc.addProductToCart(productName);
		pc.displayToastMessage();
		CartPage cp = pc.goToCartPage();


		boolean match = cp.verifyProductDisplay(productName);		
		Assert.assertTrue(match);
		CheckoutPage checkoutPage = cp.goToCheckout();

		
		checkoutPage.selectCrediCard();
		checkoutPage.addCreditCardNumber("9334 3901 0179 7992");
		

		checkoutPage.addCVV("790");	
		checkoutPage.selectCardDate("09", "29");
		
		checkoutPage.addFullName("Somesh Sunar");
		checkoutPage.addCouponCode("HAPPYNEWYEAR");
		
		checkoutPage.selectCountry("India");
		

		ConfirmationPage conPage = checkoutPage.submitOrder();
		String confirmMsg = conPage.getConfirmMsg();
		Assert.assertEquals(confirmMsg,"THANKYOU FOR THE ORDER.");
		
	}
	
	@Test(dependsOnMethods = {"submitOrder"})
	public void OrderHistoryTest() {
		ProductCatalogue pc = lp.loginApplication("someshsunar@gmail.com", "Zxcvbnm@123");
		 OrderPage op = pc.goToOrdersPage();
//		 Assert.assertTrue(op.VerifyOrderDisplay(productName));
	}
	

	
	@DataProvider(name="dp")
	public Object[][] getData() throws IOException{
		
//		HashMap<String,String> map = new HashMap<>();
//		map.put("email","someshsunar@gmail.com");
//		map.put("password", "Zxcvbnm@123");
//		map.put("product", "ZARA COAT 3");
//		
//		HashMap<String,String> map2 = new HashMap<>();
//		map2.put("email","rohan@gmail.com");
//		map2.put("password", "asdfghjkl@123");
//		map2.put("product", "ADIDAS ORIGINAL");
//		
//		HashMap<String,String> map3 = new HashMap<>();
//		map3.put("email","monishakumari@gmail.com");
//		map3.put("password", "Maira3@12");
//		map3.put("product", "IPHONE 13 PRO");
		
		List<HashMap<String,String>> data =  getJsonDataToMap(System.getProperty("user.dir") + "\\src\\test\\java\\RahulShettyAcademy\\Data\\PurchaseOrder.json");
		
		
		
		Object[][] data1 = {{data.get(0)},{data.get(1)},{data.get(2)}};
				
		return data1;
	}
		
		

	

}
