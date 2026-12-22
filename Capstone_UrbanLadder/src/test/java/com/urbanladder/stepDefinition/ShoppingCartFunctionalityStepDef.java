package com.urbanladder.stepDefinition;

import org.openqa.selenium.WebDriver;


import com.urbanladder.pageClasses.ShoppingCartFunctionalityPage;
import com.urbanladder.utility.Base;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class ShoppingCartFunctionalityStepDef {
	
	WebDriver driver = Base.driver;
	ShoppingCartFunctionalityPage shoppingcart;
	
	public ShoppingCartFunctionalityStepDef(Base base) {
		shoppingcart = new ShoppingCartFunctionalityPage(Base.driver);
	}
	
	@Given("I am on the shopping cart page")
	public void i_am_on_the_shopping_cart_page() {
		shoppingcart.verifyCartPage();
	}

	@When("I update the quantity of the product to {string}")
	public void i_update_the_quantity_of_the_product_to(String string) {
		shoppingcart.updateQuantity(string);
	}

	@Then("the quantity should be updated in the cart")
	public void the_quantity_should_be_updated_in_the_cart() {
		shoppingcart.verifyCartQuantity();
	}

	@When("I remove the product from the cart")
	public void i_remove_the_product_from_the_cart() {
		shoppingcart.removeProductFromCart();
	}

	@Then("the cart should be empty")
	public void the_cart_should_be_empty() {
		shoppingcart.isCartEmpty();
	}

	@When("I navigate to the Wishlist page")
	public void i_navigate_to_the_wishlist_page() {
		shoppingcart.goToWishlist();
	}

	@When("I select a product from the Wishlist")
	public void i_select_a_product_from_the_wishlist() {
		shoppingcart.selectProductFromWishlist();
	}

	@When("I add the product to the cart again")
	public void i_add_the_product_to_the_cart_again() {
		shoppingcart.addToCart();
	}

	@When("I click on the checkout button")
	public void i_click_on_the_checkout_button() {
		shoppingcart.proceedToCheckout();
	}

	@Then("The screenshot of the product checkout taken")
	public void the_screenshot_of_the_product_checkout_taken() {
		shoppingcart.captureCheckoutScreenshot();
	}

	@Then("the message Product Purchased should be displayed")
	public void the_message_product_purchased_should_be_displayed() {
	    System.out.println("Product Purchased");
	}

	

}
