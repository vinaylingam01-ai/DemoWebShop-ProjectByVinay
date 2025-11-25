package org.dwsapp.pagerepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class NotebookProductPage 
{
	/*
	@FindBy(xpath = "//a[@href='/computers']")
	private WebElement computerHE;
	@FindBy(xpath = "//a[@href='/notebooks']")
	private WebElement notebooksHE;	
	*/
	@FindBy(linkText = "14.1-inch Laptop")
	private WebElement productTextLink;
	@FindBy(xpath = "//input[@id='add-to-cart-button-31']")
	private WebElement addToCartButton;
	
	public NotebookProductPage(WebDriver driver)
	{
		PageFactory.initElements(driver,this);
	}
	
	public WebElement getProductTextLink()
	{
		return productTextLink ;
	}
	/*
	public WebElement getComputerHE()
	{
		return computerHE ;
	}
	public WebElement getNotebookHE()
	{
		return notebooksHE ;
	}
	*/
	public WebElement getAddToCartButton()
	{
		return addToCartButton ;
	}	

}
