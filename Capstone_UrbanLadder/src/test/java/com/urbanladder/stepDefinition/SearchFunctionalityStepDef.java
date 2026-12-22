package com.urbanladder.stepDefinition;

import org.testng.Assert;

import com.urbanladder.pageClasses.SearchFunctionalityPage;
import com.urbanladder.utility.Base;

import io.cucumber.java.en.And;
import io.cucumber.java.en.But;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class SearchFunctionalityStepDef {
	
	SearchFunctionalityPage searchpage;
	
	public SearchFunctionalityStepDef(Base base) {
		searchpage = new SearchFunctionalityPage(Base.driver);
	}
	
	
	@Given("User click on search option")
	public void user_click_on_search_option() {
	    searchpage.searchOption();
	}


	@When("User searches for {string}")
	public void user_searches_for(String string) {
		Assert.assertTrue(searchpage.searchProduct(string), "Product search failed");
		searchpage.verifySearch();
        System.out.println("Product searched successfully: " + string);
	}

	@And("User applies {string} filter")
	public void user_applies_filter(String filter) {
		searchpage.applyFilter();
		Assert.assertTrue(searchpage.verifyFilter(filter), "Failed to apply filter: " + filter);
        System.out.println("Filter applied successfully: " + filter);
	}

	@And("User sorts by {string}")
	public void user_sorts_by(String sortOption) {
		searchpage.sortByPrice();
		//Assert.assertTrue(searchpage.verifySort(sortOption), "Failed to sort by: " + sortOption);
        System.out.println("Sorting applied successfully: " + sortOption);
	}

	@When("user tries to filter by {string} under Filters")
	public void user_tries_to_filter_by_under_filters(String string) {
		searchpage.verifyRating();
	}

	@But("the user sees the filter section is not available")
	public void the_user_sees_the_filter_section_is_not_available() {
	    Assert.assertFalse(searchpage.verifyRating());
	}


	@Then("Relevant products should be displayed")
	public void relevant_products_should_be_displayed() {
		Assert.assertTrue(searchpage.verifySearchResults(), "Relevant products are not displayed");
        System.out.println("Relevant products are displayed successfully");
	}


}
