package org.trainingPlaywright.tests;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.trainingPlaywright.base.BaseTest;
import org.trainingPlaywright.constants.AppConstants;

public class HomePageTest extends BaseTest {
	
	@DataProvider
	public Object[][] getProductData() {
		return new Object[][] {
			{"MacBook"},
			{"IMac"},
			{"Samsung"}
		};
	}
	
	@Test
	public void homePageTitleTest() {
		String actualTitle = homePage.getHomePage();
		System.out.println(actualTitle);
		Assert.assertEquals(actualTitle, AppConstants.HOME_PAGE_TITLE);
	}
	
	@Test
	public void homePageTitleTestURL() {
		String actualTitleURL = homePage.getHomePageURL();
		System.out.println(actualTitleURL);
		Assert.assertEquals(actualTitleURL, prop.getProperty("url").trim());
	}
	
	@Test(dataProvider = "getProductData")
	public void searchTest(String productName) {
		String actualSearchHeader = homePage.doSearch(productName);
		System.out.println(actualSearchHeader);
		Assert.assertEquals(actualSearchHeader, "Search - "+productName);
	}
}

