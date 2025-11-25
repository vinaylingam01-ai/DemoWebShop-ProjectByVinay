package org.dwsapp.pagerepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CellphoneProductPage
{
	@FindBy(linkText = "Smartphone")
	private WebElement productTextLink;
	@FindBy(xpath = "//input[@id='add-to-cart-button-43']")
	private WebElement addToCartButton;
	
	public CellphoneProductPage(WebDriver driver)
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
