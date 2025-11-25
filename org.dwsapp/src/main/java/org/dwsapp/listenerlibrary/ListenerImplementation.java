package org.dwsapp.listenerlibrary;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.dwsapp.genericlibrary.BaseConfig;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.io.FileHandler;
import org.testng.ITestListener;
import org.testng.ITestResult;



public class ListenerImplementation implements ITestListener
{
	@Override
	public void onTestFailure(ITestResult result)
	{
		//
		String methodName = result.getName();
		//
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd-hh-mm-ss");
		String customTime = sdf.format(new Date()); 
		//1
		TakesScreenshot ts = (TakesScreenshot)BaseConfig.stdriver;
		//2
		File temp = ts.getScreenshotAs(OutputType.FILE);
		//3
		File pemt = new File("./src/test/resources/TestScreenshot/screenshot"+methodName+customTime+".png");
		//4
		try {
			FileHandler.copy(temp, pemt);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		System.out.println("screentshot sucessful");
	}


}
