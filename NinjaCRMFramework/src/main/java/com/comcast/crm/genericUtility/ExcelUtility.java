package com.comcast.crm.genericUtility;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelUtility {
		
	public String getDataFromExcel(String SheetName, int rowNum, int celNum) throws Throwable {
		FileInputStream fis = new FileInputStream("C:\\Users\\Lenovo-QSP\\git\\repository3\\NinjaCRMFramework\\resources\\Campaign.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		String data = wb.getSheet(SheetName).getRow(rowNum).getCell(celNum).toString();
		return data;
	}
	

	public int getRowCount(String SheetName) throws Throwable {
		FileInputStream fis = new FileInputStream("C:\\Users\\Lenovo-QSP\\git\\repository3\\NinjaCRMFramework\\resources\\Campaign.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		int rowCount = wb.getSheet(SheetName).getLastRowNum();
		return rowCount;
	}

	public void setDataintoExcel(String SheetName, int rowNum, int celNum, String data) throws Throwable {
		FileInputStream fis = new FileInputStream("C:\\Users\\Lenovo-QSP\\git\\repository3\\NinjaCRMFramework\\resources\\Campaign.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		wb.getSheet(SheetName).getRow(rowNum).createCell(celNum).setCellValue(data);

		FileOutputStream fos = new FileOutputStream("C:\\Users\\Lenovo-QSP\\git\\repository3\\NinjaCRMFramework\\resources\\Campaign.xlsx");
		wb.write(fos);
		wb.close();
	}

}
