package org.dwsapp.producttest;

import org.dwsapp.genericlibrary.BaseConfig;
import org.dwsapp.genericlibrary.ExcelLibrary;
import org.dwsapp.pagerepository.AccessoriesProductPage;
import org.dwsapp.pagerepository.BookProductPage;
import org.dwsapp.pagerepository.CameraProductPage;
import org.dwsapp.pagerepository.CellphoneProductPage;
import org.dwsapp.pagerepository.DesktopProductPage;
import org.dwsapp.pagerepository.NotebookProductPage;
import org.dwsapp.pagerepository.PlaceOrderPage;
import org.dwsapp.pagerepository.WelcomePage;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;

@Listeners(org.dwsapp.listenerlibrary.ListenerImplementation.class)
public class ProductTest extends BaseConfig
{
	@Test(enabled = true,priority = 1,groups = "RT")
	public void verifyHealthBook()
	{
		// create the Test information
		extenttest = extentreports.createTest("verify Healthbook");

		// steps information
		extenttest.log(Status.INFO, "Step 1: launching the browser");
		extenttest.log(Status.INFO, "Step 2: Navigating to the application via url Successful");
		extenttest.log(Status.INFO, "Step 3: verified page Successful");
		
		//waiting statement
		waitStatement();
		Reporter.log("Waiting statement successful",true);
	
		//welcomepage object creation
		welcomepage = new WelcomePage(driver);	
		Reporter.log("WelcomePage object created",true);
		
		//validate search box tf
		Assert.assertEquals(welcomepage.getSearchBoxTF().isDisplayed(),true);
		Assert.assertEquals(welcomepage.getSearchBoxTF().isEnabled(),true);
		if (welcomepage.getSearchBoxTF().isDisplayed() && welcomepage.getSearchboxButton().isEnabled()) 
			extenttest.log(Status.PASS, "Step 4: verified the Searchbox textfield is displayed and enabled");
		 else 
			extenttest.log(Status.FAIL, "Step 4: verified the Searchbox textfield is not displayed and not enabled");
		Reporter.log("Search box text field got validated ",true);
		 
		//create excellibrary object
		excellibrary = new ExcelLibrary();
		Reporter.log("ExcelLibrary object created",true);
		
		//entering data in search box tf
		enterDataOnElement(welcomepage.getSearchBoxTF(),excellibrary.readSingleData("Searchdata", 1, 1));
		extenttest.log(Status.INFO, "step 5: enter the data in searchbox textfield");
		Reporter.log("Entering the data in search box text field success",true);
		
		//validate search button 
		Assert.assertEquals(welcomepage.getSearchboxButton().isDisplayed(),true);
		Assert.assertEquals(welcomepage.getSearchboxButton().isEnabled(),true);
		if (welcomepage.getSearchboxButton().isDisplayed() && welcomepage.getSearchboxButton().isEnabled()) 
			extenttest.log(Status.PASS, "Step 6: verified the Searchbox button is displayed and enabled");
		else 
			extenttest.log(Status.FAIL, "Step 6: verified the Searchbox button is not displayed and not enabled");
		Reporter.log("Search box button got validated",true);
		
		//clicking on search button
		clickOnElement(welcomepage.getSearchboxButton());
		extenttest.log(Status.INFO, "step 7: clicked on search button");
		Reporter.log("Clicked on search button success",true);
		
		//bookproductpage object creation
		bookproductpage = new BookProductPage(driver);
		
		//validate product text link 
		Assert.assertEquals(bookproductpage.getProductTextLink().isDisplayed(),true);
		Assert.assertEquals(bookproductpage.getProductTextLink().isEnabled(),true);
		if (bookproductpage.getProductTextLink().isDisplayed() && bookproductpage.getProductTextLink().isEnabled()) 
			extenttest.log(Status.PASS, "Step 8: verified the product textlink is displayed and enabled");
		else 
			extenttest.log(Status.FAIL, "Step 8: verified the product textlink is not displayed and not enabled");
		Reporter.log("product text link got validated ",true);
		
		//click on product link
		clickOnElement(bookproductpage.getProductTextLink());
		extenttest.log(Status.INFO, "step 9: clicked on product textlink");
		Reporter.log("Clicked on product text link success",true);
		
		//validate add to cart button 
		Assert.assertEquals(bookproductpage.getAddToCartButton().isDisplayed(),true);
		Assert.assertEquals(bookproductpage.getAddToCartButton().isEnabled(),true);
		if (bookproductpage.getAddToCartButton().isDisplayed() && bookproductpage.getAddToCartButton().isEnabled()) 
			extenttest.log(Status.PASS, "Step 10: verified the Addtocart is displayed and enabled");
		else 
			extenttest.log(Status.FAIL, "Step 10: verified the Addtocart is not displayed and not enabled");
		Reporter.log("Add to cart button got validated ",true);
		
		//click on add to cart button
		clickOnElement(bookproductpage.getAddToCartButton());
		extenttest.log(Status.INFO, "step 11: clicked on add to cart button");
		Reporter.log("Clicked on add to cart button success",true);
		
		//create placeorderpage object
		placeorderpage = new PlaceOrderPage(driver);
		Reporter.log("PlaceOrderPage object created",true);
		
		//validate shopping cart link
		Assert.assertEquals(placeorderpage.getshoppingCartLink().isDisplayed(), true);
		Assert.assertEquals(placeorderpage.getshoppingCartLink().isEnabled(), true);
		if (placeorderpage.getshoppingCartLink().isDisplayed() && placeorderpage.getshoppingCartLink().isEnabled()) 
			extenttest.log(Status.PASS, "Step 12: verified the shopping cart link is displayed and enabled");
		else 
			extenttest.log(Status.FAIL, "Step 12: verified the shopping cart link is not displayed and not enabled");
		Reporter.log("Shopping cart link got validated ",true);
		
		//click on shopping cart link
		clickOnElement(placeorderpage.getshoppingCartLink());
		extenttest.log(Status.INFO, "step 13: clicked on shopping cart link");
		Reporter.log("Clicked on shopping cart link success",true);
		
		//validate terms & conditions check box
		Assert.assertEquals(placeorderpage.getTermsAndConditionButton().isDisplayed(), true);
		Assert.assertEquals(placeorderpage.getTermsAndConditionButton().isEnabled(), true);
		if (placeorderpage.getTermsAndConditionButton().isDisplayed() && placeorderpage.getTermsAndConditionButton().isEnabled()) 
			extenttest.log(Status.PASS, "Step 14: verified the  terms & conditions check box is displayed and enabled");
		else 
			extenttest.log(Status.FAIL, "Step 14: verified the  terms & conditions check box is not displayed and not enabled");
		Reporter.log("Shopping cart link got validated ",true);
		
		//click on terms & conditions check box
		clickOnElement(placeorderpage.getTermsAndConditionButton());
		extenttest.log(Status.INFO, "step 15: clicked on terms & conditions check box");
		Reporter.log("Clicked on terms & conditions check box success",true);
		
		//validate checkout button
		Assert.assertEquals(placeorderpage.getCheckoutButton().isDisplayed(), true);
		Assert.assertEquals(placeorderpage.getCheckoutButton().isEnabled(), true);
		if (placeorderpage.getCheckoutButton().isDisplayed() && placeorderpage.getCheckoutButton().isEnabled()) 
			extenttest.log(Status.PASS, "Step 16: verified the  checkout button is displayed and enabled");
		else 
			extenttest.log(Status.FAIL, "Step 16: verified the  checkout button is not displayed and not enabled");
		Reporter.log("checkout button got validated ",true);
				
		//click on checkout button
		clickOnElement(placeorderpage.getCheckoutButton());
		extenttest.log(Status.INFO, "step 17: clicked on checkout button");
		Reporter.log("Clicked on checkout button success",true);
		
		
		selectOption(excellibrary.readSingleData("Addressdata", 1, 1), placeorderpage.getCountryDropdown());
		enterDataOnElement(placeorderpage.getCityTF(),excellibrary.readSingleData("Addressdata", 2, 1));
		enterDataOnElement(placeorderpage.getAddressTF(), );
		
		
		
		
		
		
		
		
		
		
		
		
		
		waitStatement(placeorderpage.getContinueButtonBillingAddress());
		//validate continue Button Billing Address
		Assert.assertEquals(placeorderpage.getContinueButtonBillingAddress().isDisplayed(), true);
		Assert.assertEquals(placeorderpage.getContinueButtonBillingAddress().isEnabled(), true);
		if (placeorderpage.getContinueButtonBillingAddress().isDisplayed() && placeorderpage.getContinueButtonBillingAddress().isEnabled()) 
			extenttest.log(Status.PASS, "Step 18: verified the  continue Button Billing Address is displayed and enabled");
		else 
			extenttest.log(Status.FAIL, "Step 18: verified the  continue Button Billing Address is not displayed and not enabled");
		Reporter.log("checkout button got validated ",true);
				
		//click on continue Button Billing Address
		clickOnElement(placeorderpage.getContinueButtonBillingAddress());
		extenttest.log(Status.INFO, "step 19: clicked on continue Button Billing Address");
		Reporter.log("Clicked on continue Button Billing Address success",true);	
		
		waitStatement(placeorderpage.getContinueButtonShippingAddress());
		//validate continue Button shipping Address
		Assert.assertEquals(placeorderpage.getContinueButtonShippingAddress().isDisplayed(), true);
		Assert.assertEquals(placeorderpage.getContinueButtonShippingAddress().isEnabled(), true);
		if (placeorderpage.getContinueButtonShippingAddress().isDisplayed() && placeorderpage.getContinueButtonShippingAddress().isEnabled()) 
			extenttest.log(Status.PASS, "Step 20: verified the  continue Button shipping Address is displayed and enabled");
		else 
			extenttest.log(Status.FAIL, "Step 20: verified the  continue Button shipping Address is not displayed and not enabled");
		Reporter.log("checkout button got validated ",true);
				
		//click on continue Button shipping Address
		clickOnElement(placeorderpage.getContinueButtonShippingAddress());
		extenttest.log(Status.INFO, "step 21: clicked on continue Button shipping Address");
		Reporter.log("Clicked on continue Button shipping Address success",true);
		
		waitStatement(placeorderpage.getContinueButtonShipingMethod());
		//validate continue Button shipping method
		Assert.assertEquals(placeorderpage.getContinueButtonShipingMethod().isDisplayed(), true);
		Assert.assertEquals(placeorderpage.getContinueButtonShipingMethod().isEnabled(), true);
		if (placeorderpage.getContinueButtonShipingMethod().isDisplayed() && placeorderpage.getContinueButtonShipingMethod().isEnabled()) 
			extenttest.log(Status.PASS, "Step 22: verified the  continue Button shipping method is displayed and enabled");
		else 
			extenttest.log(Status.FAIL, "Step 22: verified the  continue Button shipping method is not displayed and not enabled");
		Reporter.log("checkout button got validated ",true);
				
		//click on continue Button Billing method
		clickOnElement(placeorderpage.getContinueButtonShipingMethod());
		extenttest.log(Status.INFO, "step 23: clicked on continue Button shipping method");
		Reporter.log("Clicked on continue Button shipping method success",true);
		
		waitStatement(placeorderpage.getContinueButtonPaymentMethod());
		//validate continue Button payment method
		Assert.assertEquals(placeorderpage.getContinueButtonPaymentMethod().isDisplayed(), true);
		Assert.assertEquals(placeorderpage.getContinueButtonPaymentMethod().isEnabled(), true);
		if (placeorderpage.getContinueButtonPaymentMethod().isDisplayed() && placeorderpage.getContinueButtonPaymentMethod().isEnabled()) 
			extenttest.log(Status.PASS, "Step 24: verified the  continue Button payment method is displayed and enabled");
		else 
			extenttest.log(Status.FAIL, "Step 24: verified the  continue Button payment method is not displayed and not enabled");
		Reporter.log("checkout button got validated ",true);
				
		//click on continue Button Billing method
		clickOnElement(placeorderpage.getContinueButtonPaymentMethod());
		extenttest.log(Status.INFO, "step 25: clicked on continue Button payment method");
		Reporter.log("Clicked on continue Button payment method success",true);
		
		waitStatement(placeorderpage.getContinueButtonPaymentInformation());
		//validate continue Button payment information
		Assert.assertEquals(placeorderpage.getContinueButtonPaymentInformation().isDisplayed(), true);
		Assert.assertEquals(placeorderpage.getContinueButtonPaymentInformation().isEnabled(), true);
		if (placeorderpage.getContinueButtonPaymentInformation().isDisplayed() && placeorderpage.getContinueButtonPaymentInformation().isEnabled()) 
			extenttest.log(Status.PASS, "Step 26: verified the  continue Button payment information is displayed and enabled");
		else 
			extenttest.log(Status.FAIL, "Step 26: verified the  continue Button payment information is not displayed and not enabled");
		Reporter.log("checkout button got validated ",true);
			
		//click on continue Button Billing method
		clickOnElement(placeorderpage.getContinueButtonPaymentInformation());
		extenttest.log(Status.INFO, "step 27: clicked on continue Button payment information");
		Reporter.log("Clicked on continue Button payment information success",true);
		
		waitStatement(placeorderpage.getConfrimButton());
		//validate confirm Button 
		Assert.assertEquals(placeorderpage.getConfrimButton().isDisplayed(), true);
		Assert.assertEquals(placeorderpage.getConfrimButton().isEnabled(), true);
		if (placeorderpage.getConfrimButton().isDisplayed() && placeorderpage.getConfrimButton().isEnabled()) 
			extenttest.log(Status.PASS, "Step 28: verified the  confirm Button  is displayed and enabled");
		else 
			extenttest.log(Status.FAIL, "Step 28: verified the  confirm Button is not displayed and not enabled");
		Reporter.log("checkout button got validated ",true);
				
		//click on continue Button Billing method
		clickOnElement(placeorderpage.getConfrimButton());
		extenttest.log(Status.INFO, "step 29: clicked on confirm Button");
		Reporter.log("Clicked on confirm Button success",true);
		
		extenttest.log(Status.INFO, "step 30: closing the browser");
		
			
		Reporter.log("---------->BookTest-Health Book product verified",true);
	}
	//
	@Test(enabled = false,priority = 2,groups = "RT")
	public void verifyDesktop()
	{
		//waiting statement
		waitStatement();
		Reporter.log("Waiting statement successful",true);
	
		//welcomepage object creation
		welcomepage = new WelcomePage(driver);
		Reporter.log("WelcomePage object created",true);
		
		//validate search box tf
		Assert.assertEquals(welcomepage.getSearchBoxTF().isDisplayed(),true);
		Assert.assertEquals(welcomepage.getSearchBoxTF().isEnabled(),true);
		Reporter.log("Search box text field got validated ",true);
		
		//create excellibrary object
		excellibrary = new ExcelLibrary();
		Reporter.log("ExcelLibrary object created",true);
	
		//entering data in search box tf
		enterDataOnElement(welcomepage.getSearchBoxTF(),excellibrary.readSingleData("Searchdata",4,1));
		Reporter.log("Entering the data in search box text field success",true);
		
		//validate search box button
		Assert.assertEquals(welcomepage.getSearchboxButton().isDisplayed(),true);
		Assert.assertEquals(welcomepage.getSearchboxButton().isEnabled(),true);
		Reporter.log("Search box button got validated",true);
		
		//clicking on search button
		clickOnElement(welcomepage.getSearchboxButton());
		Reporter.log("Clicked on search button",true);
		
		//create desktopproductpage object
		desktopproductpage = new DesktopProductPage(driver);
		
		//validate product text link 
		Assert.assertEquals(desktopproductpage.getProductTextLink().isDisplayed(),true);
		Assert.assertEquals(desktopproductpage.getProductTextLink().isEnabled(),true);
		Reporter.log("product text link got validated ",true);
	
		//click on product text link	
        clickOnElement(desktopproductpage.getProductTextLink());
        Reporter.log("Clicked on product text link success",true);
		
    	//validate add to cart button 
		Assert.assertEquals(desktopproductpage.getAddToCartButton().isDisplayed(),true);
		Assert.assertEquals(desktopproductpage.getAddToCartButton().isEnabled(),true);
		Reporter.log("Add to cat button got validated ",true);
	
		//click on add to cart button
        clickOnElement(desktopproductpage.getAddToCartButton());
        Reporter.log("Clicked on add to cart button success",true);
		
		Reporter.log("---------->ComputerTest-Desktop product verified",true);
	}
	@Test(enabled = false,priority = 3,groups = "IT")
	public void verifyNotebook()
	{
		//waiting statement
		waitStatement();
		Reporter.log("Waiting statement successful",true);
	
		//welcomepage object creation
		welcomepage = new WelcomePage(driver);
		Reporter.log("WelcomePage object created",true);
		
		//validate search box tf
		Assert.assertEquals(welcomepage.getSearchBoxTF().isDisplayed(),true);
		Assert.assertEquals(welcomepage.getSearchBoxTF().isEnabled(),true);
		Reporter.log("Search box text field got validated ",true);
	
		//create excellibrary object
		excellibrary = new ExcelLibrary();
		Reporter.log("ExcelLibrary object created",true);
	
		//entering data in search box tf
		enterDataOnElement(welcomepage.getSearchBoxTF(),excellibrary.readSingleData("Searchdata",5,1));
		Reporter.log("Entering the data in search box text field success",true);
		
		//validate search box button
		Assert.assertEquals(welcomepage.getSearchboxButton().isDisplayed(),true);
		Assert.assertEquals(welcomepage.getSearchboxButton().isEnabled(),true);
		Reporter.log("Search box button got validated",true);
		
		//clicking on search button
		clickOnElement(welcomepage.getSearchboxButton());
		Reporter.log("Clicked on search button success",true);

		//create notebookproductpage object
		notebookproductpage = new NotebookProductPage(driver);
		
		//validate product text link 
		Assert.assertEquals(notebookproductpage.getProductTextLink().isDisplayed(),true);
		Assert.assertEquals(notebookproductpage.getProductTextLink().isEnabled(),true);
		Reporter.log("product text link got validated ",true);
	
		//click on product text link	
		clickOnElement(notebookproductpage.getProductTextLink());
		 Reporter.log("Clicked on product text link success",true);
		
		//validate add to cart button 
		Assert.assertEquals(notebookproductpage.getAddToCartButton().isDisplayed(),true);
		Assert.assertEquals(notebookproductpage.getAddToCartButton().isEnabled(),true);
		Reporter.log("Add to cat button got validated ",true);
	
		//click on add to cart button
		clickOnElement(notebookproductpage.getAddToCartButton());
		Reporter.log("Clicked on add to cart button success",true);
		
		Reporter.log("---------->ComputerTest-Notebook product verified",true);
	}
	@Test(enabled = false,priority = 4,groups = "RT")
	public void verifyAccessories()
	{
		//waiting statement
		waitStatement();
		Reporter.log("Waiting statement successful",true);
	
		//welcomepage object creation
		welcomepage = new WelcomePage(driver);	
		
		//validate search box tf
		Assert.assertEquals(welcomepage.getSearchBoxTF().isDisplayed(),true);
		Assert.assertEquals(welcomepage.getSearchBoxTF().isEnabled(),true);
		Reporter.log("Search box text field got validated ",true);
	
		//entering data in search box tf
		enterDataOnElement(welcomepage.getSearchBoxTF(),excellibrary.readSingleData("Searchdata",6,1));
		Reporter.log("Entering the data in search box text field success",true);
		
		//validate search box button
		Assert.assertEquals(welcomepage.getSearchboxButton().isDisplayed(),true);
		Assert.assertEquals(welcomepage.getSearchboxButton().isEnabled(),true);
		Reporter.log("Search box button got validated",true);
		
		//clicking on search button
		clickOnElement(welcomepage.getSearchboxButton());
		Reporter.log("Clicked on search box success",true);

		//create accessoriesproductpage object
		accessoriesproductpage = new AccessoriesProductPage(driver);
		
		//validate product text link 
		Assert.assertEquals(accessoriesproductpage.getProductTextLink().isDisplayed(),true);
		Assert.assertEquals(accessoriesproductpage.getProductTextLink().isEnabled(),true);
		Reporter.log("product text link got validated ",true);
	
		//click on product text link	
    
		clickOnElement(accessoriesproductpage.getProductTextLink());
		Reporter.log("Clicked on product text link success",true);
		
		//validate add to cart button 
		Assert.assertEquals(accessoriesproductpage.getAddToCartButton().isDisplayed(),true);
		Assert.assertEquals(accessoriesproductpage.getAddToCartButton().isEnabled(),true);
		Reporter.log("Add to cat button got validated ",true);
	
		//click on add to cart button
		clickOnElement(accessoriesproductpage.getAddToCartButton());
		Reporter.log("Clicked on add to cart button success",true);
		
		Reporter.log("---------->ComputerTest-Accessories product verified",true);
	}
	@Test(enabled = false,priority = 5,groups = "FT")
	public void verifyCameraAndPhoto()
	{
		//waiting statement
		waitStatement();
		Reporter.log("Waiting statement successful",true);
		
		//create welcomepage object
		welcomepage = new WelcomePage(driver);
		Reporter.log("WelcomePage object created",true);
		
		//validate search box tf
		Assert.assertEquals(welcomepage.getSearchBoxTF().isDisplayed(),true);
		Assert.assertEquals(welcomepage.getSearchBoxTF().isEnabled(),true);
		Reporter.log("Search box text field got validated ",true);
		
		//create excellibrary object
		excellibrary = new ExcelLibrary();
		Reporter.log("ExcelLibrary object created",true);
	
		//entering data in search box tf
		enterDataOnElement(welcomepage.getSearchBoxTF(),excellibrary.readSingleData("Searchdata",2,1));
		Reporter.log("Entering the data in search box text field success",true);
		
		//validate search button 
		Assert.assertEquals(welcomepage.getSearchboxButton().isDisplayed(),true);
		Assert.assertEquals(welcomepage.getSearchboxButton().isEnabled(),true);
		Reporter.log("Search box button got validated",true);
		
		//clicking on search button
		clickOnElement(welcomepage.getSearchboxButton());
		Reporter.log("Clicked on search button success",true);
		
		//create cameraproductpage object
		cameraproductpage = new CameraProductPage(driver);
		
		//validate product text link 
		Assert.assertEquals(cameraproductpage.getProductTextLink().isDisplayed(),true);
		Assert.assertEquals(cameraproductpage.getProductTextLink().isEnabled(),true);
		Reporter.log("product text link got validated ",true);
		
		//click on product link
		clickOnElement(cameraproductpage.getProductTextLink());
		Reporter.log("Clicked on product text link success",true);
		
		//validate add to cart button 
		Assert.assertEquals(cameraproductpage.getAddToCartButton().isDisplayed(),true);
		Assert.assertEquals(cameraproductpage.getAddToCartButton().isEnabled(),true);
		Reporter.log("Add to cat button got validated ",true);
		
		//click on add to cart button
		clickOnElement(cameraproductpage.getAddToCartButton());
		Reporter.log("Clicked on add to cart button success",true);
		
		Reporter.log("---------->ElectronicsTest-Camera,Photo product verified",true);
	}
	//
	@Test(enabled = false,priority = 6,groups = "RT")
	public void verifyCellPhones()
	{
		//waiting statement
		waitStatement();
		Reporter.log("Waiting statement successful",true);
	
		//create welcomepage object
		welcomepage = new WelcomePage(driver);
		Reporter.log("WelcomePage object created",true);
		
		//validate search box tf
		Assert.assertEquals(welcomepage.getSearchBoxTF().isDisplayed(),true);
		Assert.assertEquals(welcomepage.getSearchBoxTF().isEnabled(),true);
		Reporter.log("Search box text field got validated ",true);
		
		//create excellibrary object
		excellibrary = new ExcelLibrary();
		Reporter.log("ExcelLibrary object created",true);
	
		//entering data in search box tf
		enterDataOnElement(welcomepage.getSearchBoxTF(),excellibrary.readSingleData("Searchdata",3,1));
		Reporter.log("Entering the data in search box text field success",true);
		
		//validate search button 
		Assert.assertEquals(welcomepage.getSearchboxButton().isDisplayed(),true);
		Assert.assertEquals(welcomepage.getSearchboxButton().isEnabled(),true);
		Reporter.log("Search box button got validated",true);
		
		//clicking on search button
		clickOnElement(welcomepage.getSearchboxButton());
		Reporter.log("Clicked on search button success",true);
		
		//create cellphoneproductpage object
		cellphoneproductpage = new CellphoneProductPage(driver);
		
		//validate product text link 
		Assert.assertEquals(cellphoneproductpage.getProductTextLink().isDisplayed(),true);
		Assert.assertEquals(cellphoneproductpage.getProductTextLink().isEnabled(),true);
		Reporter.log("product text link got validated ",true);
		
		//click on product link
		clickOnElement(cellphoneproductpage.getProductTextLink());
		Reporter.log("Clicked on product text link success",true);
		
		//validate add to cart button 
		Assert.assertEquals(cellphoneproductpage.getAddToCartButton().isDisplayed(),true);
		Assert.assertEquals(cellphoneproductpage.getAddToCartButton().isEnabled(),true);
		Reporter.log("Add to cat button got validated ",true);
		
		//click on add to cart button
		clickOnElement(cellphoneproductpage.getAddToCartButton());
		Reporter.log("Clicked on add to cart button success",true);
		
		Reporter.log("---------->ElectronicsTest-Cell Phones product verified",true);
	}
}
