package com.BookFlight.TestCases;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.BookFlight.pom.HomePage;

public class TestCases {

    WebDriver driver;

    @BeforeTest
    public void launchChromeDriver() throws InterruptedException {

        // Launch Chrome
        driver = new ChromeDriver();

        // Open website
        driver.get("https://www.makemytrip.com/");
        driver.manage().window().maximize();

        // Wait for page to load
        Thread.sleep(4000);

        // Click anywhere on page to activate popup
        driver.findElement(By.tagName("body")).click();
    }

    @Test
    public void searchFlightTickets() throws InterruptedException {

        HomePage homepage = new HomePage(driver);

        homepage.closePopUp();
        homepage.clickRoundTripButton();
        homepage.enterSourceCity("Pune");
        homepage.enterDestinationCity("Hyderabad");
        homepage.selectDepartureDate();
        homepage.selectReturnDate();
        homepage.clickSearchButton();
    }

    @AfterTest
    public void closeBrowser() {

        driver.quit();
    }
}