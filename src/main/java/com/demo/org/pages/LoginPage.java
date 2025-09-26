package com.demo.org.pages;

import com.demo.org.base.TestBase;
import io.qameta.allure.Allure;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends TestBase {

    private By login_email = By.xpath("//*[@data-qa='login-email']");
    private By login_password = By.xpath("//*[@data-qa='login-password']");
    private By btn_login = By.xpath("//*[@data-qa='login-button']");
    private By invalid_login = By.xpath("//*[text()='Your email or password is incorrect!']");

    public void userLogin(String email,String password){
        Allure.step("Enter username "+email,()->{getDriver().findElement(login_email).sendKeys(email);});
        Allure.step("Enter Password "+password,()->{getDriver().findElement(login_password).sendKeys(password);});
        Allure.step("Click Login button",()->{getDriver().findElement(btn_login).click();});

    }

    public String loginErrorMessage(){
        return getDriver().findElement(invalid_login).getText();
    }
}
