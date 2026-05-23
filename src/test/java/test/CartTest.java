package test;

import org.testng.annotations.Test;

import base.KhameeBase;

public class CartTest extends KhameeBase {

	@Test(priority = 4)
	public void cartMthd() throws Exception {

		test = extent.createTest("cart");
		cart.buttonEnabled();	
		cart.decreaseCount();		
		cart.checkout();

	}

}
