package testCase;

import java.io.IOException;
import org.testng.annotations.Test;
import pageObjects.AddRemoveElmnt;
import testBase.BaseClass;

public class TC_AE_01 extends BaseClass{
	
	@Test (priority = 1)
	public void ClickaddElementLink()
	{
		AddRemoveElmnt obj = new AddRemoveElmnt(driver);
		//click on add remove link
		logger.info("*********Clicking on add remove link text***********");
		obj.ClickAddRemoveText();
		
		logger.info("*********Finish my click add remove button Test Case***********");
	}
	
	@Test (priority = 2, invocationCount = 10)
	public void clickAddElementButton() throws IOException
	{
		AddRemoveElmnt obj1 = new AddRemoveElmnt(driver);
		//click on add element button
		logger.info("*********Clicking on add button***********");
		obj1.ClickaddButton();
		//take screenshot using utility class
		logger.info("*********Taking screenshot before deleting element button***********");
		utilities.UtilitiesTest.takeScreenShot(driver, "DeleteButtonImage");

		//verify delete button appears
//		WebElement button = driver.findElement(By.xpath("//*[@class=\"added-manually\"]"));
//		if(button.isDisplayed())
//					{System.out.println("Delete button appeared");}
//		else		{System.out.println("Delete button nahi aya");}	
		
		logger.info("*********Finish my add button Test Case***********");
	}

	@Test (priority = 3, invocationCount = 10)
	public void deleteElement() throws IOException
	{
		try
		{
		AddRemoveElmnt obj3 = new AddRemoveElmnt(driver);
		//delete element button
		logger.info("*********Clicking on Delete Button***********");
		obj3.ClickDeleteButton();
		//verify delete element button disappeared
//		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
//		Boolean deletedbutton = wait.until(ExpectedConditions.invisibilityOfElementLocated(By.xpath("//button[text()='Delete']")));
//		if(deletedbutton)
//		{
//			System.out.println("Delete button invisibilty wala true hua");
//		}
//		else
//		{
//			System.out.println("Delete button invisibility wala False aya");
//		}
		//capture screenshot of all delete button deleted
		logger.info("*********Taking screenshot after delete buttons***********");
		utilities.UtilitiesTest.takeScreenShot(driver, "ScreenshotAfterDelete");
		}
		catch (Exception e)
		{
			logger.error("******Test Failed******");
			logger.debug("******Debug logs*****");
		}
		
		logger.info("*********Finish my Test Case***********");
	}
}
