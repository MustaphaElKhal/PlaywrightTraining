package org.trainingPlaywright.tests;

import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import org.trainingPlaywright.factory.PlaywrightFactory;
import org.trainingPlaywright.pages.HomePage;

import com.microsoft.playwright.Page;


public class HomePageTest {
	PlaywrightFactory pf;
	Page page;
	HomePage homePage;
	
	@BeforeTest
	public void setup() {
		pf = new PlaywrightFactory();
		page = pf.initBrowser("chromium");
		homePage = new HomePage(page);
	}
	
	@Test
	public void homePageTitleTest() {
		String actualTitle = homePage.getHomePage();
		System.out.println(actualTitle);
		Assert.assertEquals(actualTitle, "Your Store");
	}
	
	@Test
	public void homePageTitleTestURL() {
		String actualTitleURL = homePage.getHomePageURL();
		System.out.println(actualTitleURL);
		Assert.assertEquals(actualTitleURL, "https://naveenautomationlabs.com/opencart/");
	}
	
	@AfterTest
	public void tearDown() {
		page.context().browser().close();
	}
	
}

