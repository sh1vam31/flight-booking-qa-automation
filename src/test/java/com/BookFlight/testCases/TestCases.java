package com.BookFlight.testCases;

import com.BokkFlight.pom.HomePage;
import org.openqa.selenium.Beta;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class TestCases {

    WebDriver driver;

    @BeforeTest
    public void launchChromeBrowser(){
        driver = new ChromeDriver();
        driver.get("https://www.makemytrip.com/");
        driver.manage().window().maximize();
    }

    @Test
    public void searchFlightTickets() throws InterruptedException{
        HomePage homepage = new HomePage(driver);

        homepage.closePopup();
        homepage.clickRounfTripButton();
        homepage.enterSourseCity("Pune, India");
        homepage.enterDestinationCity("Hyderabad, India");
        homepage.selectDepartureDate();
        homepage.selectReturndate();
        homepage.clickSearchbutton();

    }

    @AfterClass
    public void closeBrowser(){
        driver.quit();
    }



}
