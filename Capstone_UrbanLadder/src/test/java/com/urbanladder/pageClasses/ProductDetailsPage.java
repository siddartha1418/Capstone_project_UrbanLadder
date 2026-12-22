package com.urbanladder.pageClasses;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ProductDetailsPage {
	private WebDriver driver;
    private WebDriverWait wait;
    private Actions action;
    
    public ProductDetailsPage(WebDriver driver) {
		this.driver = driver;
		this.action = new Actions(driver);
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	}
    //product details
    By selectProduct = By.xpath("//div[@id='wrapper']//div[@class='row']//li[2]");
    By productTitle = By.xpath("//a[text()='Taran Teak Wood Sofa']");
    By outOfStock = By.xpath("//div[text()='Sold Out']");
    By productDescription = By.xpath("//div[@class='row clearfix productinfodetails']");
  
    By productPrice = By.xpath("//div[@class='price final']");
    
    //WishList
    By wishList = By.xpath("//span[@class='icofont icofont-heart_outline_thick wishicon']"); 
    By wishlist_Page = By.xpath("//a[@id='header-icon-wishlist']");
    By wishListProduct = By.xpath("//span[contains(text(),'Taran Teak Wood Sofa')]");
    
    //AddToCart
    By addToCart_Button = By.xpath("//button[@id='add-to-cart-button']");
    By cartProductTitle = By.xpath("//a[text()='Taran Teak Wood Sofa']");
    
    public void findAndClickOnProduct() {
        try {
            WebElement product = wait.until(ExpectedConditions.presenceOfElementLocated(selectProduct));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", product);
            wait.until(ExpectedConditions.visibilityOf(product));
            wait.until(ExpectedConditions.elementToBeClickable(product));
            
            action.moveToElement(product).perform();
            product.click();
            
            System.out.println("Clicked on Product Name" );
        } catch (Exception e) {
            System.out.println("Failed to click on product "  +": " + e.getMessage());
        }
    }
    
    public String verifyProductTitle() {
        try {
            WebElement productTitleElement = wait.until(ExpectedConditions.visibilityOfElementLocated(productTitle));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", productTitleElement);
            String productTitleText = productTitleElement.getText();
            System.out.println("Validated product title: " + productTitleText);
            return productTitleText;
        } catch (TimeoutException e) {
            System.out.println("Failed to validate product title");
            return null; 
        }
    }
    public boolean verifyAvailability() {
        boolean result;
        try {
            WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(5));
            WebElement outOfStockElement = shortWait.until(ExpectedConditions.presenceOfElementLocated(outOfStock));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", outOfStockElement);
            result = true;
            System.out.println("Product is out of stock");
        } catch (Exception e) {
            result = false;
            System.out.println("Product is available");
        }
        return result;
    }
    public String verifyProductDescription() {
        try {
            WebElement productDescriptionElement = wait.until(ExpectedConditions.visibilityOfElementLocated(productDescription));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", productDescriptionElement);
            String productDescriptionText = productDescriptionElement.getText();
            System.out.println("Validated product description: " + productDescriptionText);
            return productDescriptionText;
        } catch (Exception e) {
            System.out.println("Failed to validate product description: " + e.getMessage());
            return null; 
        }
    }
    public boolean getProductPrice() {
        boolean result;
        try {
            WebElement Price = wait.until(ExpectedConditions.visibilityOfElementLocated(productPrice));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", Price);
            String productPriceText = Price.getText();
            System.out.println("Validated product price: " + productPriceText);
            result = true;
        } catch (Exception e) {
            System.out.println("Failed to validate product price: " + e.getMessage());
            result = false;
        }
        return result;
    }
    public boolean addToWishlist() {
        boolean result;
        try {
            WebElement wishlistIcon = wait.until(ExpectedConditions.elementToBeClickable(wishList));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", wishlistIcon);            
            wishlistIcon.click();
            System.out.println("Added product to wishlist");
            result = true;
        } catch (Exception e) {
            System.out.println("Failed to add product to wishlist: " + e.getMessage());
            result = false;
        }
        return result;
    }
    public boolean wishlistPageNavigation() {
        boolean result;
        try {
            WebElement wishlistPage = wait.until(ExpectedConditions.elementToBeClickable(wishlist_Page));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", wishlistPage);            
            wishlistPage.click();
            System.out.println("Navigated to wishlist page");
            result = true;
        } catch (Exception e) {
            System.out.println("Failed to navigate to wishlist page: " + e.getMessage());
            result = false;
        }
        return result;
    }
    public boolean verifyWishlist() {
        boolean result;
        try {
            WebElement productTitle = wait.until(ExpectedConditions.visibilityOfElementLocated(wishListProduct));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", productTitle);  
            
            String actualProductName = productTitle.getText();
            System.out.println(actualProductName + " is in the wishlist");
            result = true;
        } catch (Exception e) {
            System.out.println("Failed to validate wishlist: " + e.getMessage());
            result = false;
        }
        return result;
    }
    public boolean addToCart() {
        boolean result;
        try {
            WebElement addToCartButton = wait.until(ExpectedConditions.elementToBeClickable(addToCart_Button));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", addToCartButton);            
            addToCartButton.click();
            System.out.println("Added product to cart");
            result = true;
        } catch (Exception e) {
            System.out.println("Failed to add product to cart: " + e.getMessage());
            result = false;
        }
        return result;
    }
    public boolean verifyCart() {
        boolean result;
        try {
            WebElement productTitle = wait.until(ExpectedConditions.visibilityOfElementLocated(cartProductTitle));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", productTitle);            
            
            String actualProductName = productTitle.getText();
            System.out.println(actualProductName + " is in the cart");
            result = true;
        } catch (Exception e) {
            System.out.println("Failed to validate cart: " + e.getMessage());
            result = false;
        }
        return result;
    }
    
    

    
}
