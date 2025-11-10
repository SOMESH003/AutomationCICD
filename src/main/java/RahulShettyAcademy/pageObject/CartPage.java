package RahulShettyAcademy.pageObject;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import RahulShettyAcademy.AbstractComponents.AbstractComponent;

public class CartPage extends AbstractComponent{
	
	WebDriver driver;

	public CartPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	
	@FindBy(css=".cartSection h3")
	List<WebElement> cartProducts;
	
	@FindBy(xpath="//li[@class='totalRow']/button")
	WebElement checkoutEle;
	
	
	public boolean verifyProductDisplay(String productName) {
		boolean match=false;
		for(int i=0; i<cartProducts.size(); i++) {
			WebElement prod = cartProducts.get(i);
			if(prod.getText().equalsIgnoreCase(productName)) {
				match = true;
			}
		}
		return match;
	}
	
	public CheckoutPage goToCheckout() {
		checkoutEle.click();
		CheckoutPage checkoutPage = new CheckoutPage(driver);
		return checkoutPage;
	}

}
