package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class BrokenImages extends BasePage {
	
	public BrokenImages(WebDriver driver)
	{
		super(driver);
	}

	@FindBy(xpath = "//*[@id=\"content\"]/ul/li[4]/a")
	WebElement lkBrknImg;
	
	public void ClickBrokenImageLink()
	{
		lkBrknImg.click();
	}
}
