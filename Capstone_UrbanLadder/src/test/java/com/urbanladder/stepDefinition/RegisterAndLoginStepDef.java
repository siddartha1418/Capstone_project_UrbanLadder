package com.urbanladder.stepDefinition;

import java.util.List;
import java.util.Map;

import org.testng.Assert;

import com.urbanladder.pageClasses.RegisterAndLoginPage;
import com.urbanladder.utility.Base;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class RegisterAndLoginStepDef {
	RegisterAndLoginPage page;

	public RegisterAndLoginStepDef(Base base) {
		page = new RegisterAndLoginPage(Base.driver);
	}

	@Given("user navigates to the signUp page at the profile icon")
	public void user_navigates_to_the_sign_up_page_at_the_profile_icon() {
	    page.clickSignUp_ProfileIcon();
	}

	@When("the user enters with correct email {string} and valid password {string}")
	public void the_user_enters_with_correct_email_and_valid_password(String email, String password) {
	    page.signUpWithEmailPassword(email, password);
	}

	@And("clicks on the Sign Up button")
	public void clicks_on_the_sign_up_button() {
	    page.clickSignUpButton();
	}

//	@Then("the user should be successfully logged in")
//	public void the_user_should_be_successfully_logged_in() {
//	    page.successfulSignUp();
//	}
	@Given("user navigates to profile under profile icon")
	public void user_navigates_to_profile_under_profile_icon() {
	    page.clickProfileUnderProfileIcon();
	}

	@And("clicks on the edit button and change password")
	public void clicks_on_the_edit_button_and_change_password() {
	   page.clickEditAndChangePassword();
	}

	@When("the user enters below details")
	public void the_user_enters_below_details(io.cucumber.datatable.DataTable dataTable) {
		java.util.Map<String, String> row = dataTable.asMaps(String.class, String.class).get(0);
	    page.enterDetails(row.get("Name"), row.get("Number"), row.get("newPassword"));
	}

	@And("User click on update")
	public void user_click_on_update() {
	    page.clickOnUpdate();
	}

	@Then("user gets this {string} prompt as success")
	public void user_gets_this_prompt_as_success(String string) {
		Assert.assertTrue(page.prompt(string));
		System.out.println(string);

	}

	@When("the user enters {string} and {string} to login")
	public void the_user_enters_and_to_login(String string, String string2) {
	    page.loginWithEmailPassword(string, string2);
	}

	@And("click the login button")
	public void click_the_login_button() {
	    page.logIn();
	}

	@Then("the user should see the {string} prompt page")
	public void the_user_should_see_the_prompt_page(String string) {
	    Assert.assertTrue(page.prompt1(string));
	    System.out.println("Account details updated");
	}
	
}
