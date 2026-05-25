package tests;

import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import utilities.BaseClass;
import pages.AmazonPage;

public class AmazonTest extends BaseClass {

    AmazonPage ap;

    @BeforeTest
    public void start() {

        setup();

        ap = new AmazonPage(driver);
    }

    @Test
    public void amazonAssignmentTest() throws Exception {

        ap.searchWatch();

        ap.selectAnalogueDisplay();

        ap.selectLeatherBand();

        ap.selectTitanBrand();

        ap.selectDiscount();

        ap.selectPriceRange(4000,8000);

        ap.printProductDetails();
    }

    @AfterTest
    public void closeBrowser() {

        tearDown();
    }
}