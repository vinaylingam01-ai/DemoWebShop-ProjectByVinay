package org.dwsapp.pagerepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class DesktopProductPage 
{
	@FindBy(linkText = "Build your own cheap computer")
	private WebElement productTextLink;
	@FindBy(xpath = "//input[@id='add-to-cart-button-72']")
	private WebElement addToCartButton;
	
	public DesktopProductPage(WebDriver driver)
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
