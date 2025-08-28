package excel_poi;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ReadingMultipleData
{

	public static void main(String[] args) throws IOException
	{
		FileInputStream fis = new FileInputStream("‪C://Users//user//Desktop//testscript.xlsx");
		
		Workbook wb = WorkbookFactory.create(fis);
		
		int count = wb.getSheet("InvalidLogin").getLastRowNum();
		
		for(int i=1;i<=count;i++)
		{
			String un = wb.getSheet("InvalidLogin").getRow(i).getCell(0).getStringCellValue();
			
			String pwd = wb.getSheet("InvalidLogin").getRow(i).getCell(0).getStringCellValue();
			
			System.out.println(un +" "+pwd);

			
		}

	}

}
