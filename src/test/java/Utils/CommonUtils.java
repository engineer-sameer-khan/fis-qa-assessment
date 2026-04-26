package Utils;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class CommonUtils {
	public static boolean isElementPresent(WebDriver driver, By by) {
		if(driver.findElements(by).size()>0)
			return true;
		else
			return false;
	}
	
	public static int productsInCart(WebDriver driver) {
		boolean isCartHaveProduct = isElementPresent(driver, By.xpath("//span[contains(@aria-label,'Your shopping')]/span"));
		if(isCartHaveProduct) {
			WebElement cart = driver.findElement(By.xpath("//span[contains(@aria-label,'Your shopping')]/span"));
			return Integer.parseInt(cart.getText());
		}
		else {
			return 0;
		}
	}
}