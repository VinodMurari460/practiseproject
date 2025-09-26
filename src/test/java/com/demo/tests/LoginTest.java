package com.demo.tests;

import com.demo.org.base.TestBase;
import com.demo.org.pages.HomePage;
import com.demo.org.pages.LoginPage;
import io.qameta.allure.*;
import io.qameta.allure.testng.AllureTestNg;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;


@Listeners({AllureTestNg.class})
@Epic("Login Module")
@Feature("Valid Login")
public class LoginTest extends TestBase {

    HomePage homePage;
    LoginPage loginPage;

    @BeforeMethod
    public void setUp(){
        initialization();
        homePage = new HomePage();
        loginPage = new LoginPage();
    }

    @Test
    @Description("Testing login functionality with valid user details")
    public void TestValidLogin() {
        homePage.clickLogin();
        loginPage.userLogin("testqa1as@gmail.com","testqa123");
        Assert.assertEquals(homePage.getLoggedInUser(),"Logged in as testqa");
    }

    @Test
    @Description("Testing login functionality with invalid user details")
    public void TestInvalidLogin() {
        homePage.clickLogin();
        loginPage.userLogin("testqa123@gmail.com","testqa123");
        Allure.step("Verifying error message",()->{
            Assert.assertEquals(loginPage.loginErrorMessage(),
                    "Your email or password is incorrect!","Error message is not correct");
        });


    }


    @AfterMethod
    public void teardown(){
        getDriver().quit();
    }
}
