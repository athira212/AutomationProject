package test;

import org.testng.annotations.Test;

import base.KhameeBase;

public class ShopAllProductsTest extends KhameeBase {

	@Test(priority = 3)
	public void allProductsMthd() throws Exception {

		test = extent.createTest("products");
		products.productsClick();
		products.availability();
		Thread.sleep(4000);
		products.dressSelection();
	}

}
