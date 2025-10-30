package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class ProductPage {
    private WebDriver driver;

    public ProductPage(WebDriver driver) {
        this.driver = driver;
    }

    public void open() {
        driver.get("http://localhost:8080/");
    }

    public void go_to_new_product() {
        driver.findElement(By.linkText("Add New Product")).click();
    }

    public void fill_new_product_form(String name, String price) {
        driver.findElement(By.name("name")).sendKeys(name);
        driver.findElement(By.name("price")).sendKeys(price);
        driver.findElement(By.tagName("button")).click();
    }

    public boolean is_product_in_list(String name, String price) {
        WebElement table = driver.findElement(By.tagName("table"));
        return table.getText().contains(name) && table.getText().contains(price);
    }

    public void edit_product(String name) {
        driver.findElement(By.xpath("//td[contains(text(),'" + name + "')]/../td/a[text()='Edit']")).click();
    }

    public void fill_edit_product_form(String new_name, String new_price) {
        WebElement name_input = driver.findElement(By.name("name"));
        name_input.clear();
        name_input.sendKeys(new_name);

        WebElement price_input = driver.findElement(By.name("price"));
        price_input.clear();
        price_input.sendKeys(new_price);

        driver.findElement(By.tagName("button")).click();
    }

    public void delete_product(String name) {
        driver.findElement(By.xpath("//td[contains(text(),'" + name + "')]/../td/a[text()='Delete']")).click();
    }
}

