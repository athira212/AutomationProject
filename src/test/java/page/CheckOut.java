package page;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CheckOut {

	WebDriver driver;

	@FindBy(id = "email")
	WebElement Email;

	@FindBy(xpath = "//*[contains(@placeholder,'First name')]")
	WebElement firstName;

	@FindBy(xpath = "//*[contains(@placeholder,'Last name')]")
	WebElement lastName;

	@FindBy(xpath = "//*[contains(@placeholder,'Address')]")
	WebElement address;

	@FindBy(xpath = "//*[contains(@placeholder,'City')]")
	WebElement city;

	@FindBy(xpath = "//*[contains(@placeholder,'PIN code')]")
	WebElement pinCode;

	@FindBy(xpath = "//*[contains(@placeholder,'Phone')]")
	WebElement phone;

	@FindBy(id = "checkout-pay-button")
	WebElement payNow;

	public CheckOut(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	public void fillDetails(String mailId, String fname, String lname, String adressField, String cityField,
			String postalCode, String phoneNumber) {

		Email.sendKeys(mailId);
		firstName.sendKeys(fname);
		lastName.sendKeys(lname);
		address.sendKeys(adressField);
		city.sendKeys(cityField);
		pinCode.sendKeys(postalCode);
		phone.sendKeys(phoneNumber);

	}

	public void payAmount() {
		new Actions(driver).scrollToElement(payNow).perform();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		WebElement payNowButton = wait.until(ExpectedConditions.elementToBeClickable(By.id(
				"checkout-pay-button")));
		
		payNowButton.click();
	}

}
