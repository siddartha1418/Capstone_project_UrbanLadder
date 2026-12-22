package com.urbanladder.pageClasses;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import org.testng.Assert;

public class RegisterAndLoginPage {
	WebDriver driver;
	Actions action;
	WebDriverWait wait;
	
	public RegisterAndLoginPage(WebDriver driver) {
		this.driver = driver;
		this.action = new Actions(driver);
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	}
	//Steps for signUp process
	By profileOption = By.xpath("//span[contains(@class, 'user-profile-icon')]");
	By signUp = By.id("header-icon-signup");
	
	By email = By.id("spree_user_email"); 
	By password = By.xpath("//div[@class='password-wraps']//input[2]");
	By signUpButton = By.xpath("//input[@value='Sign Up']");
	By alreadySignUp = By.xpath("(//li[@class='ulmessage error'])[1]");
	
	//Login
	By userEmail =By.xpath("//div[@id='login-section']//div[@id='login-module']//input[@id='spree_user_email']");
	By userPass = By.xpath("//div[@id='login-section']//div[@id='login-module']//input[@id='spree_user_password']\r\n");
	By logIn = By.xpath("//div[@id='login-section']//input[@id='ul_site_login']");
	
	//Steps to edit password
	By profile = By.id("header-icon-profile");
	By edit = By.id("edit");
	By inputName = By.id("user_name");
	By inputMobile = By.id("user_mobile");
	By changePassword = By.id("change_password");
	By newPassword = By.id("user_password");
	By confirmPassword = By.id("user_password_confirmation");
	By updateButton = By.cssSelector("input[value='Update']");
	By success = By.xpath("//div[contains(text(),'Account updated')]");
	By myAccount = By.xpath("//h1[normalize-space()='My Account']");
	
	
	
	public boolean clickSignUp_ProfileIcon() {
		action.moveToElement(driver.findElement(profileOption));
		action.moveToElement(driver.findElement(signUp)).click().build().perform();
		boolean result;
		try {
			wait.until(ExpectedConditions.visibilityOfElementLocated(profileOption));
			wait.until(ExpectedConditions.visibilityOfElementLocated(signUp));
			result = true;
            System.out.println("SignUp Button clicked successFully");
        } catch (TimeoutException e) {
            result = false;
            System.out.println("SignUp Option Not available");
        }
        return result;
    }
		
	
	public boolean signUpWithEmailPassword(String emailId, String pwd) {
		driver.findElement(email).sendKeys(emailId);
		 driver.findElement(password).sendKeys(pwd);
		boolean result;
		try {
		    wait.until(ExpectedConditions.visibilityOfElementLocated(email));
		    wait.until(ExpectedConditions.visibilityOfElementLocated(password));
		    result=true;
		    System.out.println("Email and Password Entered Successfully");
		}
		catch (TimeoutException e) {
            result = false;
            System.out.println("Email and Password not available");
        }
        return result;
	}
	
	public void clickSignUpButton() {
		driver.findElement(signUpButton).click();
		
	}
//	public void successfulSignUp() {
//		wait.until(ExpectedConditions.visibilityOfElementLocated(profileOption));
//		action.moveToElement(driver.findElement(profileOption));
//		//Assert.assertTrue(driver.findElement(profile).isDisplayed());
//	}
	
	public void clickProfileUnderProfileIcon() {
		action.moveToElement(driver.findElement(profileOption));
		action.moveToElement(driver.findElement(profile)).click().build().perform();
	}
	
	public boolean clickEditAndChangePassword() {
		driver.findElement(edit).click();
		driver.findElement(changePassword).click();
		boolean result;
		try {
			wait.until(ExpectedConditions.visibilityOfElementLocated(changePassword));
			result = true;
		}
		catch (TimeoutException e) {
	           result = false;
	           System.out.println("Change password option is not available");
	       }
	       return result;
		
	}
	
	public void enterDetails(String name, String number, String newpwd) {
		driver.findElement(inputName).sendKeys(name);
		driver.findElement(inputMobile).sendKeys(number);
		driver.findElement(newPassword).sendKeys(newpwd);
		driver.findElement(confirmPassword).sendKeys(newpwd);
		 try {
		        wait.until(ExpectedConditions.visibilityOfElementLocated(inputName));
		        wait.until(ExpectedConditions.visibilityOfElementLocated(inputMobile));
		        wait.until(ExpectedConditions.visibilityOfElementLocated(newPassword));
		        wait.until(ExpectedConditions.visibilityOfElementLocated(confirmPassword));
		        
		        System.out.println("Details entered successfully");
		    } catch (Exception e) {
		        System.out.println("Failed to enter details: " + e.getMessage());
		    }
		
	}
	public void clickOnUpdate() {
		driver.findElement(updateButton).click();
	}
	public boolean loginWithEmailPassword(String emailId, String newpwd) {
		driver.findElement(userEmail).sendKeys(emailId);
		 driver.findElement(userPass).sendKeys(newpwd);
		boolean result;
		try {
		    wait.until(ExpectedConditions.visibilityOfElementLocated(userEmail));
		    wait.until(ExpectedConditions.visibilityOfElementLocated(userPass));
		    result=true;
		    System.out.println("Email and Password Entered Successfully");
		}
		catch (TimeoutException e) {
           result = false;
           System.out.println("Email and Password not available");
       }
       return result;
	}
	
	public boolean prompt(String message) {
		boolean result = false;
		try {
		    wait.until(ExpectedConditions.visibilityOfElementLocated(success));
		    result = driver.findElement(success).getText().contains(message);
		} catch (Exception e) {
		    System.out.println("Element not found or not visible: " + e.getMessage());
		}
		return result;
	}
	
	
	public boolean logIn() {
		
		driver.findElement(logIn).click();
		boolean result;
		try {
			wait.until(ExpectedConditions.visibilityOfElementLocated(logIn));
			result=true;
		}
		catch(Exception e) {
			result = false;
		    System.out.println("Element not found or not visible: " + e.getMessage());
		}
		return result;
	}
	public boolean prompt1(String message) {
		boolean result = false;
		try {
		    wait.until(ExpectedConditions.visibilityOfElementLocated(myAccount));
		    result = driver.findElement(myAccount).getText().contains(message);
		} catch (Exception e) {
		    System.out.println("Element not found or not visible: " + e.getMessage());
		}
		return result;
	}

}
