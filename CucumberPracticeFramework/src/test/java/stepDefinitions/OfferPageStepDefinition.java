package stepDefinitions;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import PageObjects.LandingPage;
import PageObjects.OffersPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import utils.TestContextSetup;

public class OfferPageStepDefinition {

	public String offerPageProductName;
	public TestContextSetup testContextSetup;
	
	public OfferPageStepDefinition(TestContextSetup testContextSetup)
	{
		this.testContextSetup = testContextSetup;
	}
	
	@Then("^user searched for (.+) shortname in offers page$")
	public void user_searched_for_tom_shortname_in_offers_page(String shortName) throws InterruptedException {
		switchToOffersPage();
		
		OffersPage offersPage=testContextSetup.pageObjectManager.getOffersPageObject();
		offersPage.searchProduct(shortName);
		 Thread.sleep(5000);
		 offerPageProductName=offersPage.getProductName();
	}
	
	public void switchToOffersPage()
	{
		LandingPage landingPage = testContextSetup.pageObjectManager.getLandingPageObject();
		landingPage.clickTopDeals();
		testContextSetup.genericUtils.switchWindowToChild();
	}

	@Then("validate product name in offers page matches with Landing Page")
	public void validate_product_name_in_offers_page_matches_with_landing_page() {
	    // Write code here that turns the phrase above into concrete actions
	    Assert.assertEquals(offerPageProductName, testContextSetup.landingPageProductName);
	}
}
