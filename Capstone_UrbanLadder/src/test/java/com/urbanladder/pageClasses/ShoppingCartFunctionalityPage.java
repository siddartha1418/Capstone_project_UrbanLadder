package com.urbanladder.pageClasses;

import java.io.File;
import java.time.Duration;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ShoppingCartFunctionalityPage {
	private WebDriver driver;
    private WebDriverWait wait;
    private Actions action;
    
    public ShoppingCartFunctionalityPage(WebDriver driver) {
		this.driver = driver;
		this.action = new Actions(driver);
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }
    
    By verifyCartpage = By.xpath("//ul[@id='checkout-step-address']");
    By cartQuantity = By.xpath("//select[@id='select_0_quantity']");
    By QuantityDropdown = By.id("select_0_quantity");
    By deleteButton = By.xpath(" //a[@id='delete_line_item_14518230']//div[@class='icofont-cross_thin']");
    By emptyCartMessage = By.xpath("//p[text()='Your cart is empty']");
 
    By wishlistLink = By.xpath("//a[text()='Wishlist']");
    By wishlistPage = By.xpath("//div[@id='shortlist-badge']");
    By wishlistProduct = By.xpath("//span[contains(text(),'Taran Teak Wood Sofa ')]");
    By addToCart = By.xpath("//button[@id='add-to-cart-button']");
    
    By checkoutButton = By.id("checkout-link");
    
    public boolean verifyCartPage() {
        boolean result;
        try {
            WebElement cartPageElement = wait.until(ExpectedConditions.visibilityOfElementLocated(verifyCartpage));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", cartPageElement);
            System.out.println("Cart page is displayed");
            result = true;
        } catch (Exception e) {
            System.out.println("Failed to verify cart page: " + e.getMessage());
            result = false;
        }
        return result;
    }
    public String verifyCartQuantity() {
        try {
            WebElement quantityDropdown = wait.until(ExpectedConditions.visibilityOfElementLocated(cartQuantity));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", quantityDropdown);
            Select select = new Select(quantityDropdown);
            String selectedQuantity = select.getFirstSelectedOption().getText();
            System.out.println("Validated cart quantity: " + selectedQuantity);
            return selectedQuantity;
        } catch (Exception e) {
            System.out.println("Failed to validate cart quantity: " + e.getMessage());
            return null;
        }
    }
    
    public boolean updateQuantity(String quantity) {
        boolean result;
        try {
            WebElement dropdown = wait.until(ExpectedConditions.elementToBeClickable(QuantityDropdown));
            Select select = new Select(dropdown);
            select.selectByVisibleText(quantity);
            System.out.println("Updated product quantity to " + quantity);
            result = true;
        } catch (Exception e) {
            System.out.println("Failed to update product quantity: " + e.getMessage());
            result = false;
        }
        return result;
    }

    public boolean removeProductFromCart() {
        boolean result;
        try {
            wait.until(ExpectedConditions.elementToBeClickable(deleteButton)).click();
            System.out.println("Removed product from cart");
            result = true;
        } catch (Exception e) {
            System.out.println("Failed to remove product from cart: " + e.getMessage());
            result = false;
        }
        return result;
    }

    public boolean isCartEmpty() {
        boolean result;
        try {
            result = wait.until(ExpectedConditions.visibilityOfElementLocated(emptyCartMessage)).isDisplayed();
            System.out.println("Cart empty verification result: " + result);
        } catch (Exception e) {
            System.out.println("Failed to verify if cart is empty: " + e.getMessage());
            result = false;
        }
        return result;
    }

    public boolean goToWishlist() {
        boolean result;
        try {
            wait.until(ExpectedConditions.elementToBeClickable(wishlistLink)).click();
            wait.until(ExpectedConditions.visibilityOfElementLocated(wishlistLink));
            System.out.println("Navigated to wishlist");
            result = true;
        } catch (Exception e) {
            System.out.println("Failed to navigate to wishlist: " + e.getMessage());
            result = false;
        }
        return result;
    }

    public boolean selectProductFromWishlist() {
        boolean result;
        try {
            wait.until(ExpectedConditions.elementToBeClickable(wishlistProduct)).click();
            System.out.println("Selected product from wishlist");
            result = true;
        } catch (Exception e) {
            System.out.println("Failed to select product from wishlist: " + e.getMessage());
            result = false;
        }
        return result;
    }

    public boolean addToCart() {
        boolean result;
        try {
            WebElement addToCartButton = wait.until(ExpectedConditions.elementToBeClickable(addToCart));
            ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", addToCartButton);
            addToCartButton.click();
            System.out.println("Added product to cart");
            result = true;
        } catch (Exception e) {
            System.out.println("Failed to add product to cart: " + e.getMessage());
            result = false;
        }
        return result;
    }

    public boolean proceedToCheckout() {
        boolean result;
        try {
            wait.until(ExpectedConditions.elementToBeClickable(checkoutButton)).click();
            System.out.println("Proceeded to checkout");
            result = true;
        } catch (Exception e) {
            System.out.println("Failed to proceed to checkout: " + e.getMessage());
            result = false;
        }
        return result;
    }
    public boolean captureCheckoutScreenshot() {
        boolean result;
        try {
            TakesScreenshot ts = (TakesScreenshot) driver;
            File source = ts.getScreenshotAs(OutputType.FILE);
            String destination = "src\\test\\resources\\Screenshots/screenshots/Checkout_Success.png";
            File finalDestination = new File(destination);
            FileUtils.copyFile(source, finalDestination);
            System.out.println("Screenshot captured at: " + destination);
            result = true;
        } catch (Exception e) {
            System.out.println("Failed to capture screenshot: " + e.getMessage());
            result = false;
        }
        return result;
    }

    
    
    

}
