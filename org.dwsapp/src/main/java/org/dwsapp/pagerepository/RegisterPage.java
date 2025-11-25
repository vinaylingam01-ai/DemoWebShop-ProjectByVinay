package org.dwsapp.pagerepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RegisterPage 
{
	@FindBy(xpath = "//input[@id='gender-male']")
	private WebElement genderMale;
	@FindBy(xpath = "//input[@id='gender-female']")
	private WebElement genderFemale;
	@FindBy(xpath = "//input[@id='FirstName']")
	private WebElement firstName;
	@FindBy(xpath = "//input[@id='LastName']")
	private WebElement lastName;
	@FindBy(xpath = "//input[@id='Email']")
	private WebElement email;
	@FindBy(xpath = "//input[@id='Password']")
	private WebElement password;
	@FindBy(xpath = "//input[@id='ConfirmPassword']")
	private WebElement confirmPassword;
	@FindBy(xpath = "//input[@id='register-button']")
	private WebElement registerButton;
	
	public RegisterPage(WebDriver driver)
	{
		PageFactory.initElements(driver,this);
	}
	
	public WebElement getGenderMale()
	{
		return genderMale ;
	}
	public WebElement getGenderFemale()
	{
		return genderFemale ;
	}
	public WebElement getFirstname()
	{
		return firstName ;
	}
	public WebElement getLastName()
	{
		return lastName ;
	}
	public WebElement getEmail()
	{
		return email ;
	}
	public WebElement getPassword()
	{
		return password ;
	}
	public WebElement getConfirmPassword()
	{
		return confirmPassword ;
	}
	public WebElement getRegisterButton()
	{
		return registerButton ;
	}

}
