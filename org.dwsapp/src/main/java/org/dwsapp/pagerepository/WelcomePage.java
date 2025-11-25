package org.dwsapp.pagerepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class WelcomePage 
{
	@FindBy(xpath = "//a[@href='/login']")
	private WebElement loginLink;
	@FindBy(xpath = "//a[text()='Register']")
	private WebElement registerLink;
	@FindBy(xpath = "//a[@href='/logout']")
	private WebElement logoutLink;
	@FindBy(xpath = "//input[@ value='Search store']")
	private WebElement searchBoxTF;
	@FindBy(xpath = "//input[@ value='Search']")
	private WebElement searchButton;

	public WelcomePage(WebDriver driver) 
	{
		PageFactory.initElements(driver,this);
	}
	
	public WebElement getLoginLink()
	{
		return loginLink ;
	}
	public WebElement getRegisterLink()
	{
		return registerLink ;
	}
	public WebElement getSearchBoxTF()
	{
		return searchBoxTF;
	}
	public WebElement getSearchboxButton()
	{
		return searchButton;
	}
	public WebElement getLogoutLink()
	{
		return logoutLink;
	}

}
