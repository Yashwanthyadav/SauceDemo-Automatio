package tests;


import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;

public class BrowserLaunchTest extends BaseTest {

    @Test
    public void verifyBrowserLaunch() {

        driver.get("https://sauce-demo.myshopify.com/");

        System.out.println("Website Title: " + driver.getTitle());

        System.out.println("Current URL: " + driver.getCurrentUrl());

        Assert.assertTrue(
            driver.getCurrentUrl().contains("sauce-demo.myshopify.com"),
            "Website navigation failed!"
        );
    }
}