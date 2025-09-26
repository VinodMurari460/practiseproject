package com.demo.org.pages;

import com.demo.org.base.TestBase;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage extends TestBase {

    private By btn_Login = By.xpath("//a[@href='/login']");
    private By btn_Products = By.xpath("//a[@href='/products']");
    private By btn_ViewCart = By.xpath("//a[@href='/view_cart']");
    private By logged_user = By.xpath("//*[contains(text(),'Logged in as')]");


    public void clickLogin(){
        getDriver().findElement(btn_Login).click();
    }
    public void clickOnProducts(){
        getDriver().findElement(btn_Products).click();
    }
    public void clickOnCart(){
        getDriver().findElement(btn_ViewCart).click();
    }
    public String getLoggedInUser(){
        return getDriver().findElement(logged_user).getText();
    }

}
