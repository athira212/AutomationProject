package page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class Cart {

	WebDriver driver;

	@FindBy(xpath = "//*[@id=\"header-component\"]/div/div/div[3]/header-actions/a/cart-icon")
	WebElement cartButton;
	
	@FindBy(linkText = "Blue Geometric Print Short Kurti with Lace Detail - KM123")
	WebElement dress;
	
	@FindBy(xpath = "//*[@id=\"cart-form\"]/div/table/tbody/tr[2]/td[3]/button")
	WebElement minus;
	
	@FindBy(id = "how-did-you-hear-about-us")
	WebElement enquiry;
	
	@FindBy(id = "checkout")
	WebElement checkout;
	
	
	public Cart(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	public void buttonEnabled() {
			
		boolean isButtonEnabled = cartButton.isEnabled();

		if (isButtonEnabled) {
			cartButton.click();
		} else {
		    System.out.println("Cart Button is disabled.");
		}
	}
	
	public void decreaseCount() throws Exception {
		new Actions(driver).scrollToElement(dress).perform();
		minus.click();
		Thread.sleep(2000);
		new Actions(driver).scrollToElement(enquiry).perform();
		Select enquireDetails = new Select(enquiry);
		enquireDetails.selectByContainsVisibleText("YouTube");	
		
	}
	
	public void checkout() {
		
		new Actions(driver).scrollToElement(checkout).perform();
		checkout.click();
	}

}
