package stepdefinitions;

import java.time.Duration;
import java.util.Set;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import Utils.CommonUtils;
import Utils.DataConstants;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import java.util.logging.Logger;

public class EbayStepDef {

	WebDriver driver;
	int beforeCartCount;
	int afterCartCount;
	Logger log = Logger.getLogger("EbayTestLogger");
	
	@Given("I open browser and navigate to <{word}>")
	public void open_browser_and_navigate_to_url(String url) {
		driver = new ChromeDriver();
		driver.get(url);
		driver.manage().window().maximize();
		log.info("Opened the webpage : "+url);
	}
	
	@Given("I search for <{word}> and select the first product")
	public void search_product_and_select_first_product(String product) {
		driver.findElement(By.xpath(DataConstants.searchBar_xpath)).sendKeys(product+Keys.ENTER);
		waitForPageLoad(10);
		driver.findElement(By.xpath(DataConstants.searchBtn_xpath)).click();
		
		Set<String> handles = driver.getWindowHandles();
		for(String handle: handles) {
			driver.switchTo().window(handle);
		}
		log.info("Searched and selected the first "+product);
	}
	
	@And("Add the product to cart")
	public void add_the_product_to_cart() {
		beforeCartCount = CommonUtils.productsInCart(driver);
		log.info("Cart had "+beforeCartCount+" items before addding the product");
		
		driver.findElement(By.id(DataConstants.addToCart_id)).click();
		waitForPageLoad(10);
		driver.findElement(By.xpath(DataConstants.closeBtn_xpath)).click();	
		waitForPageLoad(10);
		afterCartCount = CommonUtils.productsInCart(driver);
		log.info("Cart had "+afterCartCount+" items");
		
	}
	
	@Given("Verify the cart gets updated")
	public void verify_the_cart_gets_updated() {
		Assert.assertNotEquals("The cart is not updated", beforeCartCount, afterCartCount);
	}
	
	@And("I close the browser")
	public void closeBrowser() {
		driver.quit();
	}

	public void waitForPageLoad(int waitInSeconds) {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(waitInSeconds));
	}
}