package com.demo.org.pages;

import com.demo.org.base.TestBase;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SignupPage extends TestBase {

    private By signup_email = By.xpath("//*[@data-qa='signup-email']");
    private By signup_name = By.xpath("//*[@data-qa='signup-name']");
    private By btn_signup = By.xpath("//*[@data-qa='signup-button']");

    private By invalid_user = By.xpath("//*[text()='Email Address already exist!']");

    public void signUpNewUser(String name,String email){
        getDriver().findElement(signup_name).sendKeys(name);
        getDriver().findElement(signup_email).sendKeys(email);
        getDriver().findElement(btn_signup).click();
    }

    public String signUpError(){
        return getDriver().findElement(invalid_user).getText();
    }

}
