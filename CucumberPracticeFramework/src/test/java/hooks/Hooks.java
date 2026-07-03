package hooks;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import factory.DriverFactory;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

public class Hooks {
	
	@Before
	public void setUp(Scenario scenario)
	{
		DriverFactory.initializeDriver();
		 System.out.println(
			        scenario.getName()
			        + " | Thread : " + Thread.currentThread().getId());
	}
	
	@After
    public void tearDown(Scenario scenario) {
		if(scenario.isFailed())
		{
			 byte[] screenshot =
				        ((TakesScreenshot)DriverFactory.getDriver())
				        .getScreenshotAs(OutputType.BYTES);

				        scenario.attach(screenshot,"image/png","Failure Screenshot");
		}
        DriverFactory.quitDriver();
    }

}
