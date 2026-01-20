package com.blazedemo.baseclass;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.*;

import com.blazedemo.pages.ConfirmationPage;
import com.blazedemo.pages.HomePage;
import com.blazedemo.pages.PurchasePage;
import com.blazedemo.pages.ReservePage;

public class BaseClass 
{
	//Project configuration class
	
	public static WebDriver driver;
	public HomePage hp;
	public ReservePage rp;
	public PurchasePage pp;
	public ConfirmationPage cp;
	
	@BeforeMethod
	public void setUp() 
	{
		driver = new EdgeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://blazedemo.com/");
		
		hp = new HomePage(driver);
		rp = new ReservePage(driver);
		pp = new PurchasePage(driver);
		cp = new ConfirmationPage(driver);
	}
	
	@AfterMethod
	public void tearDown()
	{
		driver.quit();
	}
}
