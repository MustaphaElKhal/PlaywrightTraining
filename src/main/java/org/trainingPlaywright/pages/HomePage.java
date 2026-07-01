package org.trainingPlaywright.pages;

import com.microsoft.playwright.Page;
public class HomePage {
	private Page page;
	
	private String search = "input[name='search']";
	private String searchIcon = "div#search button";
	private String searchPageHeader = "div#content h1";
	
	public HomePage(Page page) {
		this.page = page;
	}
	
	public String getHomePage() {
		return page.title();
	}
	
	public String getHomePageURL() {
		return page.url();
	}
	
	public String doSearch(String productName) {
		page.fill(search, productName);
		page.click(searchIcon);
		return page.textContent(searchPageHeader);
	}
	
}

