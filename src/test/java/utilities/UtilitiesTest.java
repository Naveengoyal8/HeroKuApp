package utilities;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import pageObjects.BasePage;

public class UtilitiesTest extends BasePage{

	public UtilitiesTest(WebDriver driver) {
		super(driver);
	}
	
	public static void takeScreenShot(WebDriver driver, String fileName)
	{
		File srcFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
		try {
			FileUtils.copyFile(srcFile, new File("C:\\Users\\singh\\eclipse-workspace\\MMM\\herokuapp\\ScreenShots\\"+fileName+".png"));
			System.out.println("Screenshot Taken : "+fileName);
		} catch (IOException e) {
			System.out.println("Error saving screenshpt"+e.getMessage());
		}
		
	}
	
	

}
