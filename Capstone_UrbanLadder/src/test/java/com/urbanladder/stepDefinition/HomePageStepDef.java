package com.urbanladder.stepDefinition;

import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import com.urbanladder.pageClasses.HomePage;
import com.urbanladder.utility.Base;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;

public class HomePageStepDef extends Base {

    WebDriver driver = Base.driver;
    HomePage homepage = new HomePage(driver);

    @Given("User navigate to browser Page")
    public void user_navigate_to_browser_page() { 
        boolean actualResult = homepage.validUrl();
        Assert.assertTrue("Failed to launch UrbanLadder browser", actualResult);
    }

    @And("User see for Top Offers Section")
    public void user_see_for_top_offers_section() {
        boolean actualResult = homepage.verifyOffers();
        Assert.assertTrue("Top Offers section is not displayed", actualResult);
    }

    @And("User Should See for Best Sellers Section")
    public void user_should_see_for_best_sellers_section() {
        boolean actualResult = homepage.verifyBestSeller();
        Assert.assertTrue("Best Sellers section is not displayed", actualResult);
    }

    @Then("User shoud see for the Search Bar for products")
    public void user_shoud_see_for_the_search_bar_for_products() {
    	boolean actualResult = homepage.verifySearchBox();
    	Assert.assertTrue("Search box is not displayed", actualResult);
    }

}
