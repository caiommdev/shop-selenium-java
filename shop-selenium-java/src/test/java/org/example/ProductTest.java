package org.example;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import static org.junit.Assert.assertTrue;

public class ProductTest {
    private WebDriver driver;
    private ProductPage productPage;

    @Before
    public void setUp() {
        System.setProperty("webdriver.chrome.driver", "/path/to/your/chromedriver");
        driver = new ChromeDriver();
        productPage = new ProductPage(driver);
        App.main(null);
    }

    @After
    public void tearDown() {
        driver.quit();
        App.stop();
    }

    @Test
    public void testCRUDProduct() {
        productPage.open();
        productPage.go_to_new_product();
        productPage.fill_new_product_form("Test Product", "10.0");
        assertTrue(productPage.is_product_in_list("Test Product", "10.0"));

        productPage.edit_product("Test Product");
        productPage.fill_edit_product_form("Updated Product", "20.0");
        assertTrue(productPage.is_product_in_list("Updated Product", "20.0"));

        productPage.delete_product("Updated Product");
    }
}
