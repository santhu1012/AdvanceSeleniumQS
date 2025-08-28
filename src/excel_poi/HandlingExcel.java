package excel_poi;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class HandlingExcel 
{

	public static void main(String[] args) throws IOException 
	{
		// TODO Auto-generated method stub
		
		FileInputStream fis = new FileInputStream("‪C://Users//user//Desktop//testscript.xlsx");
		
		Workbook wb = WorkbookFactory.create(fis);
		
	String data = 	wb.getSheet("CreateCustomer").getRow(1).getCell(2).getStringCellValue();
	System.out.println(data);
		

	}

}
