package com.urbanladder.pageClasses;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;



public class SearchFunctionalityPage {
	private WebDriver driver;
	Actions action;
    private WebDriverWait wait;
    
    public SearchFunctionalityPage(WebDriver driver) {
        this.driver = driver;
        this.action = new Actions(driver);
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
       
    }
 // Locators for Search Functionality
    
   // By homeLogo = By.xpath("//a[@class='header__topBar_logo']");
    By searchBox = By.id("search");
    By searchButton = By.id("search_button");
    By searchResult = By.xpath("//h2[contains(text(), 'Search results for')]");
    By sortElement = By.cssSelector("div[class='gname'] span");
    By sortNewArrivals = By.xpath("//li[contains(text(),'New Arrivals')]");
    By sortApplied = By.xpath("//span[normalize-space()='New Arrivals']");
    By price = By.xpath("//div[contains(text(),'Price')]");
    By minPrice = By.xpath("//div[contains(@class,'noUi-handle-lower')]");
    By maxPrice = By.xpath("//div[contains(@class,'noUi-handle-upper')]");
    By appliedFilter = By.cssSelector(".selrange-filter");
    By sortByRating = By.xpath("//option[contains(text(),'Sort by Rating')]");
    By productList = By.cssSelector(".product-title");
    

    // Click on search option 
    public boolean searchOption() {
    	action.moveToElement(driver.findElement(searchBox)).click().build().perform();
    	boolean result;
        try {
            wait.until(ExpectedConditions.elementToBeClickable(searchBox)).click();

            result = true;
            System.out.println("Successfully clicked on search Bar");
        } catch (Exception e) {
            result = false;
            System.out.println("Failed to click on search bar: " + e.getMessage());
        }
        return result;
    }

    // Search for a product
    public boolean searchProduct(String product) {
    	driver.findElement(searchBox).sendKeys(product);
        driver.findElement(searchButton).click();
        boolean result;
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(productList));
            result = true;
        } catch (TimeoutException e) {
            result = false;
            System.out.println("Failed to search product: " + e.getMessage());
        }
        return result;
    }
    //Verifying the product searched
    public boolean verifySearch() {
    	try {
            WebElement result = wait.until(ExpectedConditions.visibilityOfElementLocated(searchResult));
            System.out.println("Verified Search products");
            return result.isDisplayed();
        } catch (Exception e) {
            System.out.println("Search result not found: " + e.getMessage());
            return false;
        }
    }

    // Apply filter
    public boolean applyFilter() {
    	 boolean result;
    	    try {
    	        action.moveToElement(driver.findElement(sortElement)).perform();
    	        wait.until(ExpectedConditions.visibilityOfElementLocated(sortNewArrivals));
    	        driver.findElement(sortNewArrivals).click();
    	        System.out.println("Applied New Arrivals filter");
    	        result = true;
    	    } catch (TimeoutException e) {
    	        result = false;
    	        System.out.println("Failed to apply filter: " + e.getMessage());
    	    }
    	    return result;
    }
    //Verifying the applied filter
    public boolean verifyFilter(String content) {
        boolean result;
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(sortApplied));
            result = driver.findElement(sortApplied).getText().contains(content);
            System.out.println("Filter verification successful: " + content);
        } catch (TimeoutException e) {
            result = false;
            System.out.println("Failed to verify filter: " + e.getMessage());
        }
        return result;
    }

    // Sorting the product price
    public boolean sortByPrice() {
    	try {
    		action.moveToElement(driver.findElement(price)).perform();
            wait.until(ExpectedConditions.visibilityOfElementLocated(price));

            action.clickAndHold(driver.findElement(minPrice)).moveByOffset(15, 0).release().perform();
            action.clickAndHold(driver.findElement(maxPrice)).moveByOffset(-35, 0).release().perform();
            action.sendKeys(Keys.ENTER).perform();
            System.out.println("Price range adjusted.");
            return true;
        } catch (Exception e) {
            System.out.println("Error in sortByprice: " + e.getMessage());
            return false;
        }
    }
    //verifying sorted price
    public boolean verifySort(String content) {
        boolean result;
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(appliedFilter));
            result = driver.findElement(appliedFilter).getText().contains(content);
            System.out.println("Sort verification successful: " + content);
        } catch (Exception e) {
            result = false;
            System.out.println("Error in verifySort: " + e.getMessage());
        }
        return result;
    }

    public boolean verifyRating() {
    	boolean result;
        try {
            List<WebElement> ratings = driver.findElements(sortByRating);
            if (!ratings.isEmpty() && ratings.get(0).isDisplayed()) {
                System.out.println("Sort By rating is available");
                result = true;
            } else {
                throw new Exception("No rating is displayed");
            }
        } catch (Exception e) {
            System.out.println("Error in verifyRating: " + e.getMessage());
            result = false;
        }
        return result;
	}
	
   
 // Verify search results
    public boolean verifySearchResults() {
        boolean result;
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(productList));
            result = driver.findElement(productList).isDisplayed(); 
            Assert.assertTrue(result, "Relevant products are not displayed");
        } catch (TimeoutException e) {
            result = false;
            System.out.println("Failed to load search results: " + e.getMessage());
        }
        return result;
    }

}
