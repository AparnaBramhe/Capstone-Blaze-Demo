package com.blazedemo.listeners;

import org.testng.ITestListener;	
import org.testng.ITestResult;

import com.blazedemo.baseclass.BaseClass;
import com.blazedemo.utils.ScreenshotUtility;

public class TestListener extends BaseClass implements ITestListener 
{	
	@Override
	public void onTestFailure (ITestResult result) 
	{
		String testName = result.getMethod().getMethodName(); 
		ScreenshotUtility.captureScreenshot(driver, testName);	
		System.out.println("Screenshot captured for failed test: " + testName);
	}
}
