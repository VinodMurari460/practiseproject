package com.demo.tests;

import com.demo.org.base.TestBase;
import com.demo.org.pages.HomePage;
import com.demo.org.pages.ProductsPage;
import com.demo.org.util.WaitUtil;
import io.qameta.allure.Description;
import io.qameta.allure.testng.AllureTestNg;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners({AllureTestNg.class})
public class ProductsTest extends TestBase {

    HomePage homePage;
    ProductsPage productsPage;
    WebDriverWait wait;
    @BeforeMethod
    public void setUp(){
        initialization();
        homePage = new HomePage();
        productsPage = new ProductsPage();
    }


    @Test
    @Description("Testing products page functionality")
    public void verifyProductsPageCategories() throws InterruptedException {
        homePage.clickOnProducts();
        JavascriptExecutor js = (JavascriptExecutor) getDriver();
        js.executeScript("arguments[0].scrollIntoView();",productsPage.clickCategory("Women"));
        WaitUtil.waitForElementToBeClickable(productsPage.clickCategory("Women"),getDriver(),15).click();
        Thread.sleep(3000);
        WaitUtil.waitForElementToBeVisible(productsPage.subCategory("Women","Tops"),getDriver(),15);
        Assert.assertTrue(productsPage.subCategory("Women","TOPS").getText().equals("TOPS"));
    }

    @AfterMethod
    public void teardown(){
        getDriver().quit();
    }
}
