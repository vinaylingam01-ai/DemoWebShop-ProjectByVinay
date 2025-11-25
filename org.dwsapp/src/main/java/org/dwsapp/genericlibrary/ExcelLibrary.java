package org.dwsapp.genericlibrary;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelLibrary implements ProjectConstant
{
	public FileInputStream fis;
	public FileOutputStream fos;
    public Workbook book;
	
	public String readSingleData(String sheetname,int rownum,int coloumnnum)
	{
		try {
			fis = new FileInputStream(exelpath);
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		try {
			book = WorkbookFactory.create(fis);
		} catch (EncryptedDocumentException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return book.getSheet(sheetname).getRow(rownum).getCell(coloumnnum).getStringCellValue();
	}
}
