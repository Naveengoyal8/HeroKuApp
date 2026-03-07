package testBase;

import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class BaseClass {

	public WebDriver driver;
	public Logger logger;
	
	@BeforeClass
	@Parameters({"os","browser"})
	public void setup(String os, String brwsr)
	{
		logger = LogManager.getLogger(this.getClass());	//logger for log generate
	
		switch (brwsr.toLowerCase()) 
		{
		case "chrome" : driver = new ChromeDriver();		break;
		case "edge" : driver = new EdgeDriver();		break;
		case "firefox" : driver = new FirefoxDriver();		break;
		default: System.out.println("Invalid browser name"); return;
		}
		
		
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://the-internet.herokuapp.com/");
		driver.manage().window().maximize();
	}

	@AfterClass
	public void tearDown()
	{
		driver.quit();
	}
	

}
