package excel_poi;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ReadDataFromExcelTest 
{

	public static void main(String[] args) throws Throwable 
	{
		// TODO Auto-generated method stub
		
		//Step 1:get the excel path location &  java object of the physical excelfile
		FileInputStream fis = new FileInputStream("C:\\Users\\user\\Desktop\\data\\testscriptdata.xlsx");
		
		//Step 2:open the workbook in read mode
		Workbook wb = WorkbookFactory.create(fis);
		
		//Step 3: get the Control of the "org" sheet 
		Sheet sh = wb.getSheet("org");
		
		//Step 4: get the control of "1st" row
		Row row = sh.getRow(1);
		
		//step 5:get the control of "2st" cell and read the string data
		String data = row.getCell(3).toString();
		System.out.println(data);
		
		//Step 6: close the workbook
		wb.close();
		

	}

}
