//Enter passenger and payment information. 

package com.blazedemo.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class PurchasePage 
{
	private WebDriver driver;

	//constructor
	public PurchasePage(WebDriver driver) //driver from base class
	{
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	//locators
	@FindBy(id="inputName") private WebElement name;
	@FindBy(id="address") private WebElement address;
	@FindBy(id="city") private WebElement city;
	@FindBy(id="state") private WebElement state;
	@FindBy(id="zipCode") private WebElement zipCode;
	@FindBy(id="cardType") private WebElement cardType;
	@FindBy(id="creditCardNumber") private WebElement creditCardNumber;
	@FindBy(id="creditCardMonth") private WebElement creditCardMonth;
	@FindBy(id="creditCardYear") private WebElement creditCardYear;
	@FindBy(id="nameOnCard") private WebElement nameOnCard;
	@FindBy(css="input[type='submit']") private WebElement purchaseFlightButton;
	
	//methods
	public void enterPassengerDetails(String nm, String addr, String ct, String st, String zip, 
			String ctype, String ccno, String ccm, String ccyr, String nmc) 
	{
		name.sendKeys(nm);
		address.sendKeys(addr);
		city.sendKeys(ct);
		state.sendKeys(st);
		zipCode.sendKeys(zip);
		new Select(cardType).selectByVisibleText(ctype);
		creditCardNumber.sendKeys(ccno);
		creditCardMonth.clear();
		creditCardMonth.sendKeys(ccm);
		creditCardYear.clear();
		creditCardYear.sendKeys(ccyr);
		nameOnCard.sendKeys(nmc);
	}
	
	public ConfirmationPage purchaseFlight()
	{
		purchaseFlightButton.click();
	    return new ConfirmationPage(driver);
	}
}
