package RahulShettyAcademy.pageObject;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import RahulShettyAcademy.AbstractComponents.AbstractComponent;

public class ProductCatalogue extends AbstractComponent{
	
	WebDriver driver;
	
	public ProductCatalogue(WebDriver driver){
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	
	@FindBy(css = ".mb-3")
	List<WebElement> products;
	
	By productsBy = By.xpath("//section[@id='products']//div[@class='card']");
	
	By addToCart = By.cssSelector(".card-body button:last-of-type");
	By toastMsg = By.xpath("//div[@id='toast-container']");
	
	
	public List<WebElement> getProductList() {
		waitForElementToAppear(productsBy);
		return products;
	}
	
//	public WebElement getProductByName(String productName) {
//		List<WebElement> prodList = getProductList();
//		for(int i=0; i<prodList.size(); i++) {
//			WebElement prod = prodList.get(i).findElement(By.cssSelector("b"));
//			if(prod.getText().equalsIgnoreCase(productName)) {
//				return prodList.get(i);
//			}
//		}
//		return null;
//	}
	
	public WebElement getProductByName(String productName)
	{
		WebElement prod =	getProductList().stream().filter(product->
		product.findElement(By.cssSelector("b")).getText().equals(productName)).findFirst().orElse(null);
		return prod;
	}
	
	public void addProductToCart(String productName) {
		WebElement prod = getProductByName(productName);
		prod.findElement(addToCart).click();
		waitForElementToAppear(toastMsg);
	}
	
	public void displayToastMessage() {
		String tstMessage = driver.findElement(toastMsg).getText();
		System.out.println(tstMessage);
	}

}
