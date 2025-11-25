package org.dwsapp.genericlibrary;

import org.dwsapp.pagerepository.LoginPage;

import java.text.SimpleDateFormat;
import java.util.Date;

import org.dwsapp.pagerepository.AccessoriesProductPage;
import org.dwsapp.pagerepository.BookProductPage;
import org.dwsapp.pagerepository.CameraProductPage;
import org.dwsapp.pagerepository.NotebookProductPage;
import org.dwsapp.pagerepository.PlaceOrderPage;
import org.dwsapp.pagerepository.CellphoneProductPage;
import org.dwsapp.pagerepository.DesktopProductPage;
import org.dwsapp.pagerepository.WelcomePage;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;



public class BaseConfig extends WebDriverLibrary
{	
	public ExtentSparkReporter extendsparkreporter;
	public ExtentReports extentreports;
	public ExtentTest extenttest ;
	public ExcelLibrary excellibrary;
	public WelcomePage welcomepage;
	public LoginPage loginpage;
	public PropertiesLibrary propertieslibrary;
	public BookProductPage bookproductpage;
	public NotebookProductPage notebookproductpage;
	public CellphoneProductPage cellphoneproductpage;
	public CameraProductPage cameraproductpage;
	public DesktopProductPage desktopproductpage;
	public AccessoriesProductPage accessoriesproductpage;
	public PlaceOrderPage placeorderpage;
	
	@BeforeTest
	public void reportSetup()
	{
		//create custom time
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd-hh-mm-ss");
		String customTime = sdf.format(new Date()); 

		// create spark report
		extendsparkreporter = new ExtentSparkReporter("./AdvanceReports/report"+customTime+".html");

		// configure the SparkReport information
		extendsparkreporter.config().setDocumentTitle("Regression Testing for the demoWebShop ");
		extendsparkreporter.config().setReportName("Regressionsuite");
		extendsparkreporter.config().setTheme(Theme.STANDARD);

		// create the extentReport
		extentreports = new ExtentReports();

		// Attach the Sparkreport and extentReport
		extentreports.attachReporter(extendsparkreporter);

		// configure the system information in extentReport
		extentreports.setSystemInfo("DeviceName:", "Asus");

		extentreports.setSystemInfo("OperatingSystem:", "Window 11");
		
		extentreports.setSystemInfo("Browser:", "Chrome");

		extentreports.setSystemInfo("BrowserVersion:", "chrome-142.0.7444.61 ");
	}
	
	@Parameters({"browser","url"})
	@BeforeClass
	public void browserSetup(String browser,String url)
	{
		System.out.println("****************************************************");
		//open the browser
		openBrowser(browser);
		Reporter.log("Opening browser success",true);
		//maximize the browser
		maximizeBrowser();
		Reporter.log("Maximize browser sucess",true);
		//waiting statement
		waitStatement();
		Reporter.log("waiting statement success",true);
		//navigate to url
		navigateToApp(url);
        Reporter.log("Browser Setup Success", true);
	}

	@BeforeMethod
	public void login()
	{
		System.out.println("----------------------------------------------------");
		
		//create welcomepage object
		welcomepage = new WelcomePage(driver);
		Reporter.log("WelcomePage object created",true);
		
		//validate login link
		Assert.assertEquals(welcomepage.getLoginLink().isDisplayed(),true);
		Assert.assertEquals(welcomepage.getLoginLink().isEnabled(),true);
		Reporter.log("Login link got validated",true);
		
		//click on login link
		clickOnElement(welcomepage.getLoginLink());
		Reporter.log("Clicked on login link success",true);
		
		//create propertieslibrary object
		propertieslibrary = new PropertiesLibrary();
		Reporter.log("PropertiesLibrary object created",true);
		
		//create loginpage object
		loginpage = new LoginPage(driver);
		Reporter.log("LoginPage object created",true);
		
		//validate email tf
		Assert.assertEquals(loginpage.getEmailTF().isDisplayed(),true);
		Assert.assertEquals(loginpage.getEmailTF().isEnabled(),true);
		Reporter.log("Email text field got validated",true);
		
		//enter data into email tf
		enterDataOnElement(loginpage.getEmailTF(), propertieslibrary.readData("email"));
		Reporter.log("Entering the data in email text field is success",true);
		
		//validate password tf
		Assert.assertEquals(loginpage.getPasswordTF().isDisplayed(),true);
		Assert.assertEquals(loginpage.getPasswordTF().isEnabled(),true);
		Reporter.log("Password text field got validated",true);
		
		//enter data into password tf
		enterDataOnElement(loginpage.getPasswordTF(),propertieslibrary.readData("password"));
		Reporter.log("Entering the data in password text field is success",true);
		
		//validate login button
		Assert.assertEquals(loginpage.getloginButton().isDisplayed(),true);
		Assert.assertEquals(loginpage.getloginButton().isEnabled(),true);
		Reporter.log("Login button got validated",true);
		
		//click on login button
		clickOnElement(loginpage.getloginButton());
		Reporter.log("Clicked on login button success",true);
		Reporter.log("Login Success", true);
	}
	
	@AfterMethod
	public void logout()
	{
		//create welcomepage object
		welcomepage = new WelcomePage(driver);
		Reporter.log("WelcomePage object created",true);
		
		//validate logout link
		Assert.assertEquals(welcomepage.getLogoutLink().isDisplayed(),true);
		Assert.assertEquals(welcomepage.getLogoutLink().isEnabled(),true);
		//click on logout link
		clickOnElement(welcomepage.getLogoutLink());
		Reporter.log("Logout Success", true);
		System.out.println("----------------------------------------------------");
	}
	
	@AfterClass
	public void browserTeminate()
	{
		//close the browser
		closeBrowser();
		Reporter.log("Browser Terminate Success", true);
		System.out.println("****************************************************");
	}
	@AfterTest
	public void reportTerminate() {

		// flush the report info
		extentreports.flush();
	}

}
