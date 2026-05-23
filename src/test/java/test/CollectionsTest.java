package test;

import org.testng.annotations.Test;

import base.KhameeBase;

public class CollectionsTest extends KhameeBase {

	@Test(priority = 2)
	public void collectionMthd() throws Exception {
		test = extent.createTest("collections");
		collections.collectionClick();
		collections.bestseller();
		Thread.sleep(4000);
		collections.collectionClick();
		collections.shortKurti();
	}

}
