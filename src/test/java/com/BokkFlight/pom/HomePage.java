package com.BokkFlight.pom;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.JavascriptExecutor;
import java.time.Duration;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.TimeoutException;

public class HomePage {

    WebDriver driver;

    public HomePage(WebDriver driver){
        this.driver = driver;
    }

    By close = By.xpath("//span[@class='commonModal__close']");
    By roundTripButton = By.xpath("//li[@data-cy='roundTrip']");
    By sourceCity = By.id("fromCity");
    By sourseSearchBox = By.xpath("//input[@aria-controls='react-autowhatever-1']");
    By destinationCity = By.id("toCity");
    By destinationSearchBox = By.xpath("//input[@aria-controls='react-autowhatever-1']");
    By searchButton = By.xpath("//a[@class='primaryBtn font24 latoBold widgetSearchBtn ']");

    // Action methods
//
//    public void closePopup() throws InterruptedException{
//        Thread.sleep(5000);
//        driver.findElement(close).click();
//        Thread.sleep(2000);
//    }

    public void closePopup() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        By closeButton = By.xpath("//span[contains(@class,'commonModal__close')]");
        try {
            WebElement close = wait.until(
                    ExpectedConditions.elementToBeClickable(closeButton)
            );
            close.click();
            System.out.println("Popup closed successfully");
        } catch (TimeoutException e) {
            System.out.println("Popup not displayed. Continuing test.");
        }
    }

    public void clickRounfTripButton() throws InterruptedException{
        driver.findElement(roundTripButton).click();
        Thread.sleep(2000);
    }

    public void enterSourseCity(String fromCity) throws InterruptedException{
        driver.findElement(sourceCity).click();
        Thread.sleep(2000);
        driver.findElement(sourseSearchBox).sendKeys(fromCity);
        driver.findElement(By.xpath("//span[text()='"+fromCity+"']")).click();
    }

    public void enterDestinationCity(String toCity) throws InterruptedException{
        driver.findElement(destinationCity).click();
        Thread.sleep(2000);
        driver.findElement(destinationSearchBox).sendKeys(toCity);
        driver.findElement(By.xpath("//span[text()='"+toCity+"']")).click();
    }

    public void selectDepartureDate() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        By departureDate = By.xpath("(//div[@class='dateInnerCell'])[32]");
        WebElement date = wait.until(
                ExpectedConditions.presenceOfElementLocated(departureDate)
        );
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block:'center'});", date
        );
        wait.until(
                ExpectedConditions.elementToBeClickable(departureDate)
        ).click();
    }

    public void selectReturndate(){
        driver.findElement(By.xpath("//div[@aria-label='Wed Nov 04 2026']")).click();
    }

    public void clickSearchbutton(){
        driver.findElement(searchButton).click();
    }

}
