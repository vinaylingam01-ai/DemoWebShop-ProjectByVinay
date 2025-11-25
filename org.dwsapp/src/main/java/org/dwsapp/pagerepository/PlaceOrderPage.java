package org.dwsapp.pagerepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PlaceOrderPage 
{
	@FindBy(xpath = "//a[@class='ico-cart']")
	private WebElement shoppingCartLink;
	@FindBy(xpath = "//input[@id='termsofservice']")
	private WebElement termsAndConditions;
	@FindBy(xpath = "//button[@id='checkout']")
	private WebElement checkoutButton;
	
	@FindBy(xpath = "//input[@onclick='Billing.save()']")
	private WebElement continueButtonBillingAddress;
	@FindBy(xpath = "//input[@onclick='Shipping.save()']")
	private WebElement continueButtonShipingAddress;
	@FindBy(xpath = "//input[@onclick='ShippingMethod.save()']")
	private WebElement continueButtonShipingMethod;
	@FindBy(xpath = "//input[@onclick='PaymentMethod.save()']")
	private WebElement continueButtonPaymentMethod;
	@FindBy(xpath = "//input[@onclick='PaymentInfo.save()']")
	private WebElement continueButtonPaymentInformation;
	@FindBy(xpath = "//input[@onclick='ConfirmOrder.save()']")
	private WebElement confrimButton;
	
	@FindBy(xpath = "//select[@id='BillingNewAddress_CountryId']")
	private WebElement countryDropdown;
	@FindBy(xpath = "//input[@id='BillingNewAddress_City']")
	private WebElement cityTF;
	@FindBy(xpath = "//input[@id='BillingNewAddress_Address1']")
	private WebElement addressTF;
	@FindBy(xpath = "//input[@id='BillingNewAddress_ZipPostalCode']")
	private WebElement postalCodeTF;
	@FindBy(xpath = "//input[@id='BillingNewAddress_PhoneNumber']")
	private WebElement phoneNumberTF;

	public PlaceOrderPage(WebDriver driver) 
	{
		PageFactory.initElements(driver,this);
	}
	
	public WebElement getshoppingCartLink()
	{
		return shoppingCartLink ;
	}
	public WebElement getTermsAndConditionButton()
	{
		return termsAndConditions ;
	}
	public WebElement getCheckoutButton()
	{
		return checkoutButton ;
	}
	public WebElement getContinueButtonBillingAddress()
	{
		return continueButtonBillingAddress ;
	}
	public WebElement getContinueButtonShippingAddress()
	{
		return continueButtonShipingAddress ;
	}
	public WebElement getContinueButtonShipingMethod()
	{
		return continueButtonShipingMethod ;
	}
	public WebElement getContinueButtonPaymentMethod()
	{
		return continueButtonPaymentMethod ;
	}
	public WebElement getContinueButtonPaymentInformation()
	{
		return continueButtonPaymentInformation ;
	}
	public WebElement getConfrimButton()
	{
		return confrimButton ;
	}
	
	public WebElement getCountryDropdown()
	{
		return countryDropdown ;
	}
	public WebElement getCityTF()
	{
		return cityTF ;
	}
	public WebElement getAddressTF()
	{
		return addressTF ;
	}
	public WebElement getPostalCodeTf()
	{
		return postalCodeTF ;
	}
	public WebElement getPhoneNumberTF()
	{
		return phoneNumberTF ;
	}
	

}
