package com.demo.org.base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class TestBase {

    private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();

    public static WebDriver getDriver(){
        return driver.get();
    }

    public static void initialization(){
        System.setProperty("Webdriver.Chrome.Driver","C:\\Browser Drivers\\chromedriver.exe");
        WebDriver localDriver = new ChromeDriver();
        driver.set(localDriver);
        getDriver().manage().deleteAllCookies();
        getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
        getDriver().manage().window().maximize();
        getDriver().get("https://automationexercise.com/");
        WebDriverWait wait = new WebDriverWait(getDriver(),Duration.ofSeconds(20));
    }
}
