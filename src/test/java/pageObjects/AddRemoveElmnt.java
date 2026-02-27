package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AddRemoveElmnt extends BasePage {

	public AddRemoveElmnt(WebDriver driver)
	{
		super(driver);
	}
	
	@FindBy (xpath = "//*[@id=\"content\"]/ul/li[2]/a")
	WebElement lnkAddRemove;
	
	@FindBy (xpath = "//*[@onclick=\"addElement()\"]")
	WebElement clickAddButtn;
	
	@FindBy(xpath = "//*[@onclick=\"deleteElement()\"]")
	WebElement clickDltButton;
	
	public void ClickAddRemoveText()
	{
		lnkAddRemove.click();
	}
	
	public void ClickaddButton()
	{
		clickAddButtn.click();
	}

	public void ClickDeleteButton()
	{
		clickDltButton.click();
	}

}
