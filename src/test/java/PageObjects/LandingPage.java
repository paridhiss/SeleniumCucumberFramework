package PageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LandingPage
{
	public WebDriver driver;
	public LandingPage(WebDriver driver)
	{
		this.driver=driver;
	}
	private By search = By.xpath("//input[@class='search-keyword']");
	private By productName = By.cssSelector("h4.product-name");
	private By topDeals = By.xpath("//a[contains(text(),'Top Deals')]");
	
	public void searchProduct(String shortName)
	{
		driver.findElement(search).sendKeys(shortName);
	}
	
	public String getProductName() 
	{
		return driver.findElement(productName).getText();
	}
	
	public void clickTopDeals()
	{
		driver.findElement(topDeals).click();
	}
}
