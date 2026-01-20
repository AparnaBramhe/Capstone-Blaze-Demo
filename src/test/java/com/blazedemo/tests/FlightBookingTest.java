//Automate booking a flight from Boston to New York. 
//Assert that the confirmation page is displayed. 

package com.blazedemo.tests;

import org.testng.annotations.Test;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Listeners;

import com.blazedemo.baseclass.BaseClass;
import com.blazedemo.pages.ConfirmationPage;
import com.blazedemo.pages.HomePage;
import com.blazedemo.pages.PurchasePage;
import com.blazedemo.pages.ReservePage;

@Listeners(com.blazedemo.listeners.TestListener.class)

public class FlightBookingTest extends BaseClass 
{
	@Test(groups = "Smoke")
	public void TC01_verifyHomepage() 
	{
		Assert.assertTrue(hp.getTitle().contains("Blaze"),
				"Home Page title does not contain 'Blaze'");
	}
	
	@Test(groups = "Smoke")
	public void TC02_verifyFromCityDropdown() 
	{
		Assert.assertTrue(hp.isFromCityDisplayed(),
				"Departure city dropdown is not visible");
	}
	
	@Test(groups = "Smoke")
	public void TC03_verifyToCityDropdown() 
	{
		Assert.assertTrue(hp.istoCityDisplayed(),
				"destination city dropdown is not visible");
	}

	@Test(groups = "Functional")
	public void TC04_searchWithValidCities() 
	{
		hp.selectCities("Boston", "New York");
		hp.clickOnFindFlightsButton();
		Assert.assertTrue(rp.isResevePageDisplayed(),
				"Reserve page is not displayed");
	}

	@Test(groups = "Functional")
	public void TC05_completeFlightBooking() 
	{
		hp.selectCities("Boston", "New York");
	    hp.clickOnFindFlightsButton();
		rp.chooseFlight(2);
		pp.enterPassengerDetails("Reeta Sen", "201, Ashok nagar", "Indore", 
				"Madhya Pradesh", "673429", "Visa", "578326732566", "2", "2025", "Reeta S");
		pp.purchaseFlight();
		Assert.assertTrue(cp.isBookingConfirmed(),"Booking confirmed");
	}

	@DataProvider(name = "bookingData")
	public Object[][] getData() 
	{
		return new Object[][] 
		{
			{ "Meera Sharma", "101, MG Road", "Mumbai", "Maharashtra", "456734", "American Express",
				"457832673256", "8", "2023", "Meera S" },
			{ "Neil Rathod", "102, JM Road", "Pune", "Maharashtra", "343592", "Diner's Club",
					"357832673257", "10", "2020", "Neil R" },
			{ "Neha Verma", "103, TM Nagar", "Chennai", "Tamilnadu", "897431", "Visa", "157832673253", 
						"2", "2021", "Neha V" },
		};
	}
	@Test(dataProvider = "bookingData", groups = "Functional")
    public void TC06_multipleBookings(String name, String address, String city, String state,
    		String zipCode, String ctype, String cardno, String cardMonth, String cardYear, 
    		String nameOnCard) 
    {
		driver.get("https://blazedemo.com/");
	    
	    hp = new HomePage(driver);
	    rp = new ReservePage(driver);
	    pp = new PurchasePage(driver);
	    cp = new ConfirmationPage(driver);

	    hp.selectCities("Boston", "New York");
	    hp.clickOnFindFlightsButton();
	    
	    rp.chooseFlight(1);
	    
		pp.enterPassengerDetails(name, address, city, state, zipCode, ctype, cardno, cardMonth, 
				cardYear, nameOnCard);
		pp.purchaseFlight();
		
		Assert.assertTrue(cp.isBookingConfirmed(),
				"Booking was not successful for" + name);
    }
    
    @Test(groups = "negative")
    public void TC07_blankCreditCard() 
    {
    		hp.selectCities("Boston", "New York");
        hp.clickOnFindFlightsButton();
        rp.chooseFlight(2);
    		pp.enterPassengerDetails("Nikita Jain", "105, Chandni Chowk", "New Delhi", "Delhi", 
    				"726539", "American Express", "", "5", "2026", "Nikita J");
    		pp.purchaseFlight();
    		Assert.assertFalse(cp.isBookingConfirmed(), "Booking not confirmed due to blank card details");	
    }
	
    @Test(groups = "negative")
    public void TC08_invalidCreditCard() 
    {
        hp.selectCities("Boston", "New York");
        hp.clickOnFindFlightsButton();
        rp.chooseFlight(3);
    		pp.enterPassengerDetails("Rahul Seth", "104, East street", "Bengluru", "Karnataka", 
    				"620475", "Diner's Club", "ABCDE273", "7", "2025", "Rahul S");
    		pp.purchaseFlight();
    		Assert.assertFalse(cp.isBookingConfirmed(), "Booking not confirmed due to invalid card details");
    }
	
    @Test(groups = "negative")
    public void TC09_sameDepartureAndDestinationCity() 
    {
    		hp.selectCities("Boston", "Boston");
    		hp.clickOnFindFlightsButton();
    		Assert.assertFalse(rp.isResevePageDisplayed(), 
    				"Booking not confirmed due to departure and destination cities are same");
    }
}
