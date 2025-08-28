package excel_poi;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class WritingDataTestExcel 
{
	
	public static void main(String[] args) throws IOException 
	{
		// TODO Auto-generated method stub
		
		FileInputStream fis = new FileInputStream("‪C://Users//user//Desktop//testscript.xlsx");
		
		Workbook wb = WorkbookFactory.create(fis);
		
	 	wb.getSheet("CreateCustomer").getRow(1).getCell(4).setCellValue("pass");
	
	 	FileOutputStream fos = new FileOutputStream("‪C://Users//user//Desktop//testscript.xlsx");
	 	
	 	wb.write(fos);
	 	wb.close();
		

	}

}
