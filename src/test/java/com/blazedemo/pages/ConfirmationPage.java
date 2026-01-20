//Confirmation Page : Displays booking confirmation. 
//Validate success message.

package com.blazedemo.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ConfirmationPage 
{
	WebDriver driver;
	
	//constructor
	public ConfirmationPage(WebDriver driver) //driver from base class
	{
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	//locators
	@FindBy(tagName="h1") private WebElement confirmationMsg;
	@FindBy(css="td") private WebElement idField;
	
	//methods
	public boolean isBookingConfirmed()
	{
	    return confirmationMsg.getText().contains("Thank you");
	}
	
	public String getOrderId()
	{
		return idField.getText();
	}
}
