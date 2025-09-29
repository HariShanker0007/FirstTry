package practiceDDT;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.testng.annotations.Test;

public class Sample2 {
	public static void main(String[] args) throws Throwable {
		FileInputStream fis = new FileInputStream
				("C:\\Users\\Lenovo-QSP\\eclipse-AdvanceSelenium\\FirstPractice\\src\\test\\resources\\Book1.xlsx");

		Workbook wb = WorkbookFactory.create(fis);
		Sheet sh = wb.getSheet("Sheet1");
		String row1 = sh.getRow(1).getCell(1).getStringCellValue();
		System.out.println(row1);
	}
}
