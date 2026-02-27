package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class BasicAuth extends BasePage {
	
	public BasicAuth(WebDriver driver)
	{
		super(driver);
	}
	
	@FindBy (xpath = "//*[@id=\"content\"]/ul/li[3]/a")
	WebElement lnkBasicAuth;
	
	public void LinkBasicAuthClick()
	{
		lnkBasicAuth.click();
	}

}
