package org.dwsapp.genericlibrary;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WebDriverLibrary implements ProjectConstant
{
	public WebDriver driver;
	public static WebDriver stdriver;
	public Select select;
	
	public WebDriver openBrowser(String browser)
	{
	    if(browser.equals("chrome"))
	    {
	    	driver = new ChromeDriver();
	    	stdriver = driver;
	    }
	    else if (browser.equals("edge"))
	    {
	    	driver = new EdgeDriver();
	    	stdriver = driver;
	    }
	    else if (browser.equals("firefox"))
	    {
	    	driver = new FirefoxDriver();
	    	stdriver = driver;
	    }
	    else
	    {
	    	System.out.println("invalid input");
	    }
	    return driver;
	}
	public void navigateToApp(String url)
	{
		driver.get(url);
	}
	public void maximizeBrowser()
	{
		driver.manage().window().maximize();
	}
	public void waitStatement()
	{
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(waitduration));
	}
	public void waitStatement(WebElement element)
	{
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(waitduration));
		wait.until(ExpectedConditions.visibilityOf(element));
	}
	public void clickOnElement(WebElement element)
	{
		element.click();
	}
	public void clickOnElementUsingActions(WebElement element)
	{
		new Actions(driver).click(element).perform();
	}
	public void enterDataOnElement(WebElement element,String data)
	{
		element.clear();
		element.sendKeys(data);
	}
	public void enterDataOnElementUsingActions(WebElement element,String data)
	{
		element.clear();
		new Actions(driver).moveToElement(element).sendKeys(data).perform();
	}
	public void mouseHoverUsingActions(WebElement element)
	{
		new Actions(driver).moveToElement(element).perform();
	}
	public void selectOption(WebElement dropdown,int index)
	{
		select = new Select(dropdown);
		select.selectByIndex(index);
	}
	public void selectOption(WebElement dropdown,String visibletext)
	{
		select = new Select(dropdown);
		select.selectByVisibleText(visibletext);
	}
	public void selectOption(String value,WebElement dropdown)
	{
		select = new Select(dropdown);
		select.selectByVisibleText(value);
	}
	public void closeBrowser()
	{
		driver.close();
	}
	public void closeAllBrowser()
	{
		driver.quit();
	}

}
