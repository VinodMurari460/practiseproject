package com.demo.org.pages;

import com.demo.org.base.TestBase;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.ArrayList;
import java.util.List;

public class ProductsPage extends TestBase {

    private By search_product = By.id("search_product");
    private By submit_search = By.id("submit_search");
   // private By category = By.xpath("//a[@href='#']");

    private By category;
    public WebElement clickCategory(String option){
        category = By.xpath("//a[@href='#"+option+"']");
        return getDriver().findElement(category);
    }

    public WebElement subCategory(String option, String value){
        category = By.xpath("//*[@id='"+option+"']/div/ul/li");
        List<WebElement> elements = getDriver().findElements(category);
        WebElement subOption = null;
        for (WebElement ele : elements){
            if (ele.getText().equalsIgnoreCase(value)){
                subOption = ele;
                break;
            }
        }
        return subOption;
    }

}
