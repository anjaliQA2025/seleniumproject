package com.web;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Googlepagetest {

    WebDriver driver;
    @BeforeTest
    public void setup(){
        driver = new ChromeDriver();
    }

    @Test
    public void testgooglepagetest(){
        driver.get("http://www.google.com");
        boolean isGooglepageopen = driver.getTitle().contains("Google");
        Assert.assertTrue(isGooglepageopen,"Google was opened successfully");
    }

    @AfterTest
    public void tearDown() throws InterruptedException {
        Thread.sleep(2000);
        driver.quit();
    }
}
