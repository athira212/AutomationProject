package page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Home {

	WebDriver driver;

	@FindBy(xpath = "//*[@id=\"header-component\"]/div/div/div[2]/a/span/img")
	WebElement logo;

	public Home(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	public String titleVerify() {
		return driver.getTitle();
	}

	public void logoDisplay() {
		boolean isVisible = logo.isDisplayed();
		System.out.println("Logo is displayed: " + isVisible);
	}

	public void textPresent() {

		String bodyText = driver.findElement(By.tagName("body")).getText();
		if (bodyText.contains("Return & Refund Policy")) {
			System.out.println("Return & Refund Policy found on page source");
		} else {
			System.out.println("Return & Refund Policy not found");
		}

	}

}
