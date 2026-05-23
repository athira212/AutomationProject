package page;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ShopAllProducts {

	WebDriver driver;

	@FindBy(xpath = "//span[@class='menu-list__link-title'][normalize-space()='Shop All Products']")
	WebElement shopProducts;

	@FindBy(xpath = "//accordion-custom[@data-disable-animation-on-desktop='true']//span[@class='facets__label'][normalize-space()='Availability']")
	WebElement available;

	@FindBy(xpath = "//label[@for='Filter-filter-v-availability-1-horizontal-']//span[@class='checkbox__label-text'][normalize-space()='In stock']")
	WebElement inStock;

	@FindBy(xpath = "//*[@id=\"FacetFiltersForm--template--20847651520768__main-desktop\"]")
	WebElement menuClick;

	@FindBy(xpath = "//slideshow-slide[contains(@aria-hidden,'false')]//img[contains(@alt,'Floral Printed Empire Cut Cotton Kurta -KM111')]")
	WebElement dress;

	@FindBy(xpath = "//button[@name='plus']")
	WebElement pluss;

	@FindBy(xpath = "//button[@id='BuyButtons-ProductSubmitButton-AbHEveVJKNDFtTXloQ__add-to-cart']//span[@class='add-to-cart-text--added']")
	WebElement addToCart;

	public ShopAllProducts(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	public void productsClick() {

		shopProducts.click();
	}

	public void availability() {
		available.click();

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		WebElement inStock = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(
				"//label[@for='Filter-filter-v-availability-1-horizontal-']//span[@class='checkbox__label-text'][normalize-space()='In stock']")));
		inStock.click();
		WebElement price = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(
				"//details[contains(@data-auto-close-details,'desktop')]//span[contains(@class,'facets__label')][normalize-space()='Price']")));
		price.click();

		WebElement priceFrom = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(
				"//floating-panel-component[@class='facets__panel-content details-content color-scheme-1']//input[@id='Price-GTE']")));
		priceFrom.sendKeys("850");

		WebElement priceTo = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(
				"//floating-panel-component[@class='facets__panel-content details-content color-scheme-1']//input[@id='Price-LTE']")));
		priceTo.sendKeys("1200", Keys.ENTER);

	}

	public void dressSelection() {

		menuClick.click();
		new Actions(driver).scrollToElement(dress).perform();
		dress.click();
		new Actions(driver).scrollToElement(pluss).perform();
		pluss.click();
		addToCart.click();
	}

}
