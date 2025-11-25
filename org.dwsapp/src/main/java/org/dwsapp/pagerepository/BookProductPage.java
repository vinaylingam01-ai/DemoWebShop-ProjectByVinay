package org.dwsapp.pagerepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class BookProductPage 
{
	@FindBy(linkText = "Health Book")
	private WebElement productTextLink;
	@FindBy(xpath = "//input[@id='add-to-cart-button-22']")
	private WebElement addToCartButton;
	
	public BookProductPage(WebDriver driver)
	{
		PageFactory.initElements(driver,this);
	}
	
	public WebElement getProductTextLink()
	{
		return productTextLink ;
	}
	public WebElement getAddToCartButton()
	{
		return addToCartButton ;
	}

}
