package Bharath.Auto;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;


public class Excel {
@Test
	public void Exc() throws IOException {
		FileInputStream fis=new FileInputStream("C:\\Users\\v-bbharath\\OneDrive - Microsoft\\Documents\\Excelforeclipse.xlsx");
		XSSFWorkbook wb = new XSSFWorkbook(fis);
		XSSFSheet sheet = wb.getSheet("sheet1");
		System.out.println(sheet.getRow(1).getCell(2).getNumericCellValue() + " ");
		System.out.println(sheet.getRow(0).getCell(1).getStringCellValue());
		
		
		
		
		
		
	}
	

}
