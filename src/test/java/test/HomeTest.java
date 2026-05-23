package test;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.KhameeBase;

public class HomeTest extends KhameeBase {

	@Test(priority = 1)
	public void homeMethod() throws Exception {
		test = extent.createTest("home");
		Thread.sleep(2000);
		String actualTitle = home.titleVerify();
		String expectedTitle = "KHAAMEE | Jaipuri Cotton";
		Assert.assertEquals(actualTitle, expectedTitle, "Title comparison failed");
		home.logoDisplay();
		home.textPresent();

	}

}
