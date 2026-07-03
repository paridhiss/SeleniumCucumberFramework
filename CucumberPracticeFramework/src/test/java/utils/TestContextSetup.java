package utils;

import org.openqa.selenium.WebDriver;

import PageObjects.PageObjectManager;
import factory.DriverFactory;

public class TestContextSetup {
	
	public WebDriver driver;
	public String landingPageProductName;
	public PageObjectManager pageObjectManager; 
	public GenericUtils genericUtils;
	
	public TestContextSetup()
	{
		driver = DriverFactory.getDriver();
		pageObjectManager = new PageObjectManager(driver);
		genericUtils = new GenericUtils(driver);
		

	}

}
