package pages;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AmazonPage {

    WebDriver driver;

    public AmazonPage(WebDriver driver) {

        this.driver = driver;

        PageFactory.initElements(driver, this);
    }

    // Search Box
    @FindBy(id = "twotabsearchtextbox")
    WebElement searchBox;

    // Search Button
    @FindBy(id = "nav-search-submit-button")
    WebElement searchButton;

    @FindBy(xpath = "//span[text()='Titan']")
    WebElement titanBrand;

    
    @FindBy(xpath = "//span[contains(text(),'25% Off or more')]")
    WebElement discountFilter;

    
    @FindBy(xpath = "(//span[@class='a-price-whole'])[1]")
    WebElement firstProductPrice;

    
    @FindBy(xpath = "(//span[@class='a-price a-text-price'])[1]")
    WebElement firstProductMRP;

    
    @FindBy(xpath = "(//span[contains(text(),'%')])[1]")
    WebElement firstProductDiscount;

    public void searchWatch() {

        searchBox.sendKeys("Wrist Watches");

        searchButton.click();
    }

    public void selectAnalogueDisplay() throws InterruptedException {

        WebElement analogue = driver.findElement(
                By.xpath("//span[text()='Analogue']")
        );

        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].scrollIntoView(true);", analogue);

        Thread.sleep(2000);

        analogue.click();
    }

    public void selectLeatherBand() throws InterruptedException {

        WebElement leather = driver.findElement(
                By.xpath("//span[text()='Leather']")
        );

        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].scrollIntoView(true);", leather);

        Thread.sleep(2000);

        leather.click();
    }

    public void selectTitanBrand() throws InterruptedException {

        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].scrollIntoView(true);", titanBrand);

        Thread.sleep(2000);

        titanBrand.click();
    }

    public void selectDiscount() throws InterruptedException {

        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].scrollIntoView(true);", discountFilter);

        Thread.sleep(2000);

        discountFilter.click();
    }

//    public void selectPriceRange() throws InterruptedException {
//
//        Thread.sleep(3000);
//
//        String currentUrl = driver.getCurrentUrl();
//
//        String priceUrl = currentUrl +
//                "&low-price=4000&high-price=8000";
//
//        driver.get(priceUrl);
//    }

    public void selectPriceRange(int min, int max) {

        String currentUrl = driver.getCurrentUrl();

        String priceUrl = currentUrl +
                "&low-price=" + min +
                "&high-price=" + max;

        driver.get(priceUrl);
    }
    
    public void printProductDetails() {

        String price = firstProductPrice.getText();

        String mrp = firstProductMRP.getText();

        String discount = firstProductDiscount.getText();

        System.out.println("========== PRODUCT DETAILS ==========");

        System.out.println("Price : " + price);

        System.out.println("MRP : " + mrp);

        System.out.println("Discount : " + discount);
    }
}