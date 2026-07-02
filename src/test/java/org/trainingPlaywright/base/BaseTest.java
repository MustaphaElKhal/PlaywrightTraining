package org.trainingPlaywright.base;

import java.util.Properties;

import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.trainingPlaywright.factory.PlaywrightFactory;
import org.trainingPlaywright.pages.HomePage;
import org.trainingPlaywright.pages.LoginPage;

import com.microsoft.playwright.Page;

public class BaseTest {
	PlaywrightFactory pf;
	Page page;
	protected Properties prop;
	
	protected HomePage homePage;
	protected LoginPage loginPage;
	
	@BeforeTest
	public void setup() {
		pf = new PlaywrightFactory();
		prop = pf.init_prop();
		page = pf.initBrowser(prop);
		homePage = new HomePage(page);
	}
	
	@AfterTest
	public void tearDown() {
		page.context().browser().close();
	}
}
