package page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Collections {

	WebDriver driver;

	@FindBy(xpath = "//*[@id=\"header-component\"]/div/div/div[1]/header-menu/div/nav/div/overflow-list/li[2]/a")
	WebElement collection;

	@FindBy(xpath = "//*[@id=\"shopify-section-template--20847651717376__collection_list_Wfgh3m\"]/div[2]/div[2]/div[1]/div/a")
	WebElement bestseller;

	@FindBy(xpath = "//img[contains(@alt, 'Indigo Blue Printed A-line Kurta Set with Dupatta - KM116')]")
	WebElement dress1;

	@FindBy(xpath = "//input[@value='L']")
	WebElement size1;

	@FindBy(xpath = "//button[@id='BuyButtons-ProductSubmitButton-AbHEveVJKNDFtTXloQ__add-to-cart']//span[@class='add-to-cart-text--added']")
	WebElement addToCart;

	@FindBy(xpath = "//a[contains(@href, '/collections/short-kurti')]")
	WebElement shortK;

	@FindBy(xpath = "//slideshow-slide[@aria-hidden='false']//img[@alt='Blue Geometric Print Short Kurti with Lace Detail - KM123']")
	WebElement dress2;
	
	@FindBy(xpath = "//*[@id=\"header-component\"]/div/div/div[3]/header-actions/a/cart-icon")
	WebElement cartButton;

	public Collections(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	public void collectionClick() {

		collection.click();
	}

	public void bestseller() {
		bestseller.click();
		dress1.click();
		/*
		 * new Actions(driver).scrollToElement(size1).perform(); size1.click();
		 */
		new Actions(driver).scrollToElement(addToCart).perform();
		addToCart.click();

	}

	public void shortKurti() {

		new Actions(driver).scrollToElement(shortK).perform();
		shortK.click();
		new Actions(driver).scrollToElement(dress2).perform();
		dress2.click();
		new Actions(driver).scrollToElement(addToCart).perform();
		addToCart.click();
		
	}

}
