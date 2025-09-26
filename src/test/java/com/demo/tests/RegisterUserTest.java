package com.demo.tests;

import com.demo.org.base.TestBase;
import com.demo.org.pages.HomePage;
import com.demo.org.pages.SignupPage;
import io.qameta.allure.Description;
import io.qameta.allure.testng.AllureTestNg;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners({AllureTestNg.class})
public class RegisterUserTest extends TestBase {

    HomePage homePage;
    SignupPage signupPage;

    @BeforeMethod
    public void setUp(){
        initialization();
        homePage = new HomePage();
        signupPage = new SignupPage();
    }

    @Test
    @Description("Testing registration fucntionality")
    public void TestInvalidRegisterUser(){
        homePage.clickLogin();
        signupPage.signUpNewUser("testqa","testqa@gmail.com");
        Assert.assertEquals(signupPage.signUpError(),"Email Address already exist!");
    }

    @AfterMethod
    public void teardown(){
        getDriver().quit();
    }
}
