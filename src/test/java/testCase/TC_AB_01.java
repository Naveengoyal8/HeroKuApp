package testCase;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.ABTest;
import testBase.BaseClass;

public class TC_AB_01 extends BaseClass{
		
	@Test
	public void verifyABText()
	{
		ABTest objcls1 = new ABTest(driver);
		//click abtest on home page
		objcls1.abLinkClick();
		//verify text
		String expectedText = "Also known as split testing. This is a way in which businesses are able to simultaneously test and learn different versions of a page to see which text and/or functionality works best towards a desired outcome (e.g. a user action such as a click-through).";
		String actualText = objcls1.abTextGet();
		Assert.assertEquals(actualText,expectedText);
		System.out.println(actualText);
		System.out.println(expectedText + "  =  expected text");
	}
}
