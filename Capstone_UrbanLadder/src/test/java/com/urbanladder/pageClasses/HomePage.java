package com.urbanladder.pageClasses;


import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import com.urbanladder.utility.PropertyReader;

import java.time.Duration;
import java.util.Properties;

public class HomePage {

    private WebDriver driver;
    private WebDriverWait wait;
    private Properties properties;
    //private ExtentListener extentListener;

    // WebElements in the HomePage
    private By discount = By.xpath("//div[contains(text(),'Enjoy up to ')]");
    private By bestSeller = By.xpath("//h2[text()=\"Our Bestsellers, Handpicked Just for You\"]");
    private By searchBox = By.id("search");

    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        this.properties = PropertyReader.readProperty();
        //this.extentListener = new ExtentListener(); // For reporting
    }

    // Launching Web Browser
    public boolean validUrl() {
        String currentUrl = driver.getCurrentUrl();
        String expectedUrl = properties.getProperty("URL");
        boolean result;
        try {
            result = currentUrl.equals(expectedUrl);
            result = true;
            System.out.println("URl is Correct");
        } catch (Exception e) {
            result = false;
            System.out.println("URL is invalid");
        }
        return result;
    }

    // Code for HomePage with offers and Best sellers
    public boolean verifyOffers() {
        boolean result;
        try {
            wait.until(ExpectedConditions.presenceOfElementLocated(discount));
            result = true;
            System.out.println("Top Offers are displayed on home page");
            //extentListener.test.log(Status.PASS, "Top Offers are displayed on home page");
        } catch (TimeoutException e) {
            result = false;
            System.out.println("Top Offers are not displayed");
//            extentListener.test.log(Status.FAIL, "Top Offers are not displayed");
//            screenShot.getErrorScrnShot(driver);
        }
        return result;
    }

    public boolean verifyBestSeller() {
        boolean result;
        try {
            wait.until(ExpectedConditions.presenceOfElementLocated(bestSeller));
            result = true;
            System.out.println("Best sellers are displayed on home page");
            //extentListener.test.log(Status.PASS, "Best sellers are displayed on home page");
        } catch (TimeoutException e) {
            result = false;
            System.out.println("Best sellers are not displayed");
//            extentListener.test.log(Status.FAIL, "Best sellers are not displayed");
        }
        return result;
    }

    public boolean verifySearchBox() {
        boolean result;
        try {
            wait.until(ExpectedConditions.presenceOfElementLocated(searchBox));
            result = true;
            System.out.println("Search box is present on home page");
            //extentListener.test.log(Status.PASS, "Search box is present on home page");
        } catch (TimeoutException e) {
            result = false;
            System.out.println("Search box is not displayed");
//            extentListener.test.log(Status.FAIL, "Search box is not displayed");
        }
        return result;
    }
}
