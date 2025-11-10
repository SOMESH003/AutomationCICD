package RahulShettyAcademy.pageObject;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import RahulShettyAcademy.AbstractComponents.AbstractComponent;

public class CheckoutPage extends AbstractComponent {
	
	WebDriver driver;
	
	public CheckoutPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//div[@class='payment__type payment__type--cc active']")
	WebElement creditCardEle;
	
	@FindBy(xpath="//input[@value='4542 9931 9292 2293']")
	WebElement crediCardNumEle;
	
	@FindBy(xpath="//div[@class='field small'][2]//input")
	WebElement cvvEle;
	
	@FindBy(xpath="//div[@class='field small']/select[1]")
	WebElement monthEle;
	
	@FindBy(xpath="//div[@class='field small']/select[2]")
	WebElement yearEle;
	
	@FindBy(xpath="//input[@placeholder='Select Country']")
	WebElement countryEle;
	
	@FindBy(xpath="//div[@class='actions']//a")
	WebElement submit;
	
	@FindBy(xpath="//section[@class='ta-results list-group ng-star-inserted']//span")
	List<WebElement> countryList;
	
	By countryBox = By.xpath("//section[@class='ta-results list-group ng-star-inserted']//span");
	
	@FindBy(xpath="(//div[@class='field'])[2]//input")
	WebElement fullNameEle;
	
	@FindBy(xpath="//input[@name='coupon']")
	WebElement couponEle;
	
	
	
	public void selectCrediCard() {
		creditCardEle.click();
	}
	
	public void addCreditCardNumber(String ccNum) {
		crediCardNumEle.clear();
		crediCardNumEle.sendKeys(ccNum);
	}
	
	public void addCVV(String cvv) {
		cvvEle.sendKeys(cvv);
	}
	
	public void selectCardDate(String month, String year) {
		Select selectMonth = new Select(monthEle);
		selectMonth.selectByVisibleText(month);
		
		Select selectYear = new Select(yearEle);
		selectYear.selectByVisibleText(year);
	}
	
	public void addFullName(String fullName) {
		fullNameEle.sendKeys(fullName);
	}
	
	public void addCouponCode(String code) {
		couponEle.sendKeys(code);
	}
	
	public void selectCountry(String countryName) {
		countryEle.sendKeys(countryName);
		waitForElementToAppear(countryBox);
		
		for(WebElement con : countryList) {
			String currCountry = con.getText().trim();
			if(currCountry.equals(countryName)) {
				con.click();
			}
		}
	}
	
	public ConfirmationPage submitOrder() {
		submit.click();
		ConfirmationPage conPage = new ConfirmationPage(driver);
		return conPage;
	}
	
	
	
	
	

}
