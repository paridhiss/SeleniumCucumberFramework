package factory;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import utils.ConfigReader;

public class DriverFactory {
	public static ThreadLocal<WebDriver> driver = new ThreadLocal<>();
	private static final Logger logger =LogManager.getLogger(DriverFactory.class);
	
	
	public static void initializeDriver()
	{
		String browser = ConfigReader.getProperty("browser");
		switch(browser.toLowerCase()) {

		case "chrome":
			logger.info("Launching chrome browser");
			ChromeOptions options = new ChromeOptions();

			options.addArguments("--headless=new");
			options.addArguments("--no-sandbox");
			options.addArguments("--disable-dev-shm-usage");
			options.addArguments("--window-size=1920,1080");

			driver.set(new ChromeDriver(options));
		    break;

		case "edge":
			logger.info("Launching edge browser");
		    driver.set(new EdgeDriver());
		    break;

		case "firefox":
			logger.info("Launching firefox browser");
		    driver.set(new FirefoxDriver());
		    break;

		default:
		    throw new RuntimeException("Invalid browser : " + browser);
		}
	}
	
	public static WebDriver getDriver()
	{
		logger.info("Chrome browser launched successfully");
		return driver.get();
	}
	
	public static void quitDriver()
	{
		if(driver.get()!=null)
		{
			driver.get().quit();
		}
		logger.info("Chrome browser quitted successfully");
	}

}
