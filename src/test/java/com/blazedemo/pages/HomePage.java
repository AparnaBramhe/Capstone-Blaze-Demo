//Home Page : Choose departure and destination cities and click “Find Flights”. 
package com.blazedemo.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class HomePage 
{
	 private WebDriver driver;
	
	//constructor
	public HomePage(WebDriver driver)	//driver from BaseClass
	{
		 this.driver = driver;
		 PageFactory.initElements(driver, this);
	}
	
	//locators
	@FindBy(name="fromPort") 
	private WebElement fromCity;
	@FindBy(name="toPort") 
	private WebElement toCity;
	@FindBy(css="input[type='submit']") 
	private WebElement findFlightsButton;
	
	//methods
	public String getTitle()
	{
		return driver.getTitle();
	}
	
	public boolean isFromCityDisplayed()
	{
		return fromCity.isDisplayed();
	}
	
	public boolean istoCityDisplayed()
	{
		return toCity.isDisplayed();
	}
	
	public void selectCities(String depCity, String desCity)
	{
		new Select(fromCity).selectByVisibleText(depCity);
		new Select(toCity).selectByVisibleText(desCity);
	}
	
	public ReservePage clickOnFindFlightsButton() 
	{
		findFlightsButton.click();
		return new ReservePage(driver);
	}
}