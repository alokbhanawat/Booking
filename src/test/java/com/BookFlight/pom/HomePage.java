package com.BookFlight.pom;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;

public class HomePage {
	WebDriver driver;
	
	public HomePage(WebDriver driver) {
		this.driver=driver;		
	}
	By close = By.xpath("//span[@data-cy='closeModal']");
	By roundTripButton = By.xpath("//li[@data-cy='roundTrip']");
	By sourceCity = By.id("fromCity");
	By sourceSearchBox = By.xpath("//input[@aria-controls='react-autowhatever-1']");
	By destinationCity = By.id("toCity");
	By destinationsearchBox = By.xpath("//input[@aria-controls='react-autowhatever-1']");
	By searchButton = By.xpath("//a[@class = 'primaryBtn font24 latoBold widgetSearchBtn ']");
	
	//Action methods 
	
	public void closePopUp() throws InterruptedException {

	    Thread.sleep(4000);

	    try {
	        driver.findElement(By.xpath("//span[@data-cy='closeModal']")).click();
	    } 
	    catch (Exception e) {
	        System.out.println("Popup not displayed");
	    }
	}
	
	public void clickRoundTripButton() throws InterruptedException
	{
		driver.findElement(roundTripButton);
		Thread.sleep(2000);
	}
	
	public void enterSourceCity(String fromCity) throws InterruptedException
	{
		driver.findElement(sourceCity).click();
		Thread.sleep(2000);
		driver.findElement(destinationsearchBox).sendKeys(fromCity);
		Thread.sleep(2000);
		driver.findElement(By.xpath("//span[text()='"+fromCity+"']")).click();
	}
	
	public void enterDestinationCity(String toCity) throws InterruptedException
	{
		driver.findElement(destinationCity).click();
		Thread.sleep(2000);
		driver.findElement(sourceSearchBox).sendKeys(toCity);
		Thread.sleep(2000);
		driver.findElement(By.xpath("//span[text()='"+toCity+"']")).click();
		Thread.sleep(2000);

		
	}
	
	public void selectDepartureDate() throws InterruptedException {
		
		JavascriptExecutor js =(JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(450,510)","");
		driver.findElement(By.xpath("//div[aria-label='Sun Mar 01 2026']")).click();
		Thread.sleep(2000);

		
		
	}
	
    public void selectReturnDate() throws InterruptedException {
		
		
		driver.findElement(By.xpath("//div[aria-label='Fri Apr 03 2026']")).click();
		Thread.sleep(2000);

		
		
	}
    
    public void clickSearchButton() {
    	
    	driver.findElement(searchButton).click();
    	
    }
	
	
	


}
