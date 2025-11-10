package RahulShettyAcademy.Tests;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class StandAloneTest {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		driver.get("https://rahulshettyacademy.com/client/#/auth/login");
		WebDriverWait mywait = new WebDriverWait(driver, Duration.ofSeconds(5));
		
//		String productName = "ZARA COAT 3";
		String productName = "ADIDAS ORIGINAL";
		
		
		driver.findElement(By.xpath("//input[@id='userEmail']")).sendKeys("someshsunar@gmail.com");
		driver.findElement(By.xpath("//input[@id='userPassword']")).sendKeys("Zxcvbnm@123");
		driver.findElement(By.xpath("//input[@id='login']")).click();
		
//		WebElement loinMsgEle =  mywait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@id='toast-container']")));
		
		
		mywait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//section[@id='products']//div[@class='card']")));
		List<WebElement> products = driver.findElements(By.xpath("//section[@id='products']//div[@class='card']"));
		
		Thread.sleep(1000);
		for(int i=0; i<products.size(); i++) {
			WebElement prod = products.get(i).findElement(By.cssSelector("b"));
			System.out.println(prod.getText());
			if(prod.getText().equals(productName)) {
				products.get(i).findElement(By.xpath("//button[@class='btn w-10 rounded']")).click();
				break;
				
			}
		}
		
		
		WebElement addedMessageEle =  mywait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@id='toast-container']")));
		System.out.println(addedMessageEle.getText());
		driver.findElement(By.xpath("//button[@routerlink='/dashboard/cart']")).click();
		
		List<WebElement> cartProducts = driver.findElements(By.cssSelector(".cartSection h3"));
		
		boolean match=false;
		for(int i=0; i<cartProducts.size(); i++) {
			WebElement prod = cartProducts.get(i);
			if(prod.getText().equals(productName)) {
				match = true;
			}
		}
		
		Assert.assertTrue(match);
		
		driver.findElement(By.xpath("//li[@class='totalRow']/button")).click();
		
		// Payment details
		
		driver.findElement(By.xpath("//div[@class='payment__type payment__type--cc active']")).click();
		
		WebElement creditcard = driver.findElement(By.xpath("//input[@value='4542 9931 9292 2293']"));
		creditcard.clear();
		creditcard.sendKeys("9334 3901 0179 7992");
		
		driver.findElement(By.xpath("//div[@class='field small'][2]//input")).sendKeys("790");
		
		WebElement dateEle = driver.findElement(By.xpath("//div[@class='field small']/select[1]"));
		Select selectDate = new Select(dateEle);
		selectDate.selectByVisibleText("09");
		
		WebElement monthEle = driver.findElement(By.xpath("//div[@class='field small']/select[2]"));
		Select selectMonth = new Select(monthEle);
		selectMonth.selectByVisibleText("29");
		
		driver.findElement(By.xpath("(//div[@class='field'])[2]//input")).sendKeys("Somesh Sunar");
		driver.findElement(By.xpath("//input[@name='coupon']")).sendKeys("HAPPYNEWYEAR");
		
		driver.findElement(By.xpath("//input[@placeholder='Select Country']")).sendKeys("india");
		mywait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//section[@class='ta-results list-group ng-star-inserted']//span")));
		List<WebElement> countryList = driver.findElements(By.xpath("//section[@class='ta-results list-group ng-star-inserted']//span"));
		for(WebElement con : countryList) {
			String country = con.getText().trim();
			if(country.equals("India")) {
				con.click();
			}
		}
		
//		driver.findElement(By.xpath("//div[@class='actions']//a")).click();
		mywait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@class='actions']//a"))).click();
		
		String confirmMsg = driver.findElement(By.cssSelector(".hero-primary")).getText().trim();
		
		Assert.assertEquals(confirmMsg,"THANKYOU FOR THE ORDER.");
		
		
		
		

	}

}
