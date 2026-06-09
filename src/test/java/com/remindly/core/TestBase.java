package com.remindly.core;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.net.MalformedURLException;

public class TestBase {

    protected AppManager app = new AppManager();

    @BeforeMethod
    public void setUp() throws MalformedURLException {
        app.init();
    }
    @AfterMethod
    public void tearDown(){
        app.stop();

    }

}
/*"platformName": "Android",
  "appium:automationName": "UiAutomator2",
  "appium:platformVersion": "10.0",
  "appium:deviceName": "mob",
  "appium:appPackage": "com.blanyal.remindly",
  "appium:appActivity": "com.blanyal.remindme.MainActivity"*/