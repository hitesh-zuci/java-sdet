package com.sdet;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import static org.testng.Assert.assertEquals;
import org.testng.annotations.Test;

public class SelTest{

    @Test
    public void openGoogleAndVerifyTitle() {

        WebDriver driver = new ChromeDriver();
driver.manage().window().maximize();

driver.get("https://www.selenium.dev");

System.out.println("Title: " + driver.getTitle());
System.out.println("URL: " + driver.getCurrentUrl());
        try {
            driver.get("https://www.google.com");

            String actualTitle = driver.getTitle();

            assertEquals(actualTitle, "Google");

        } finally {
            driver.quit();
        }
    }
}

