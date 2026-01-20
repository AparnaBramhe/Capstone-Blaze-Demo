//Reserve Page : Lists available flights and choose a flight.

package com.blazedemo.pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ReservePage 
{
	private WebDriver driver;
	
	//constructor
	public ReservePage(WebDriver driver)	//driver from base class
	{
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	//locator
	@FindBy(css="input[type='submit']") 
	private List<WebElement> chooseFlightButtons;
	
	//methods
	public boolean isResevePageDisplayed()
	{
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    return wait.until(ExpectedConditions.titleContains("reserve"));
	}
	
	public PurchasePage chooseFlight(int index) 
	{
		if(index >= 0 && index < chooseFlightButtons.size()) 
		{
			chooseFlightButtons.get(index).click();
		}
		else 
		{
			throw new IllegalArgumentException("Flight index out of range");
		}
		return new PurchasePage(driver);
	}	
}
