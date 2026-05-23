package test;

import org.testng.annotations.Test;

import base.KhameeBase;

public class CheckOutTest extends KhameeBase {

	@Test(priority = 5)
	public void checkoutMthd() throws Exception {

		test = extent.createTest("checkout");
		checkout.fillDetails("athiraayiliyath@gmail.com", "Athira", "A", "Sreedharam ,Chittethukkara", "Kakkanad",
				"682037", "9495027893");
		checkout.payAmount();

	}

}
