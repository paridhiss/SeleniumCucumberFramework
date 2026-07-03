package stepDefinitions;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import PageObjects.LandingPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import utils.TestContextSetup;

public class LandingPageStepDefinition {

	public TestContextSetup testContextSetup;
	
	public LandingPageStepDefinition(TestContextSetup testContextSetup)
	{
		this.testContextSetup=testContextSetup;
	}
	
	@Given("User is on GreenCart Landing page")
	public void user_is_on_green_cart_landing_page() {
		testContextSetup.driver.get("https://rahulshettyacademy.com/seleniumPractise/#/");
	}
	
	@When("^user searched with Shortname (.+) and extracted actual name of product$")
	public void user_searched_with_shortname_and_extracted_actual_name_of_product(String shortName) throws InterruptedException {
		LandingPage landingPage=testContextSetup.pageObjectManager.getLandingPageObject();
	   landingPage.searchProduct(shortName);
	   Thread.sleep(5000);
	   testContextSetup.landingPageProductName=landingPage.getProductName().split("-")[0].trim().toString();
	   System.out.println(testContextSetup.landingPageProductName);
	}

}
