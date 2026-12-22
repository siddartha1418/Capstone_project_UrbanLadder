package com.urbanladder.stepDefinition;

import org.openqa.selenium.WebDriver;

import com.urbanladder.pageClasses.ProductDetailsPage;
import com.urbanladder.utility.Base;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class ProductDetailsStepDef {
	
	WebDriver driver = Base.driver;
	ProductDetailsPage productdetailspage;
	
	public ProductDetailsStepDef(Base base) {
		productdetailspage = new ProductDetailsPage(Base.driver);
	}
	@Given("User selects product and click")
	public void user_selects_product_and_click() {
		productdetailspage.findAndClickOnProduct();
	}
	@Then("Product title should be Validated")
	public void product_title_should_be_validated() {
		productdetailspage.verifyProductTitle();
	}

	@Then("Product description should be Validated")
	public void product_description_should_be_validated() {
		productdetailspage.verifyAvailability();
		productdetailspage.verifyProductDescription();
	}

	@Then("Product price should be Validated")
	public void product_price_should_be_validated() {
		productdetailspage.getProductPrice();
	}

	@When("User adds the product to the wishlist")
	public void user_adds_the_product_to_the_wishlist() {
		productdetailspage.addToWishlist();
	}

	@Then("Product should be added to the wishlist")
	public void product_should_be_added_to_the_wishlist() {
		productdetailspage.verifyWishlist();
	}

	@And("User click on product from th wishlist")
	public void user_click_on_product_from_th_wishlist() {
	    productdetailspage.findAndClickOnProduct();
	}

	@When("User adds the product to the cart")
	public void user_adds_the_product_to_the_cart() {
		productdetailspage.addToCart();
	}

	@Then("Product should be added to the cart")
	public void product_should_be_added_to_the_cart() {
		productdetailspage.verifyCart();
	}

}
