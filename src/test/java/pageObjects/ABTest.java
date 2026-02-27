package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ABTest extends BasePage{

	public ABTest(WebDriver driver) 
	{
		super(driver);
	}
	
	@FindBy (xpath = "//*[@id=\"content\"]/ul/li[1]/a")
	WebElement lnkABText;
	
	@FindBy (xpath = "//*[@class=\"example\"]/p")
	WebElement abGetText;
	
	public void abLinkClick()
	{
		lnkABText.click();
	}
	
	public String abTextGet()
	{
		String actualText = abGetText.getText();
		return actualText;
	}

}
