package excel_poi;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ReadMultipleDataFromExcel {

	public static void main(String[] args) throws Throwable {
		// TODO Auto-generated method stub

		//Step 1:get the excel path location &  java object of the physical excelfile
				FileInputStream fis = new FileInputStream("C:\\Users\\user\\Desktop\\data\\testscriptdata.xlsx");
				
				//Step 2:open the workbook in read mode
				Workbook wb = WorkbookFactory.create(fis);
				
				//Step 3: get the Control of the "org" sheet 
				Sheet sh = wb.getSheet("sheet1");
				
				int rowcount = sh.getLastRowNum();
				
				for(int i=1;i<=rowcount;i++)
				{
					Row row = sh.getRow(i);
					
				String column1Data = 	row.getCell(0).toString();
					String column2Data = row.getCell(1).toString();
					
					System.out.println(column1Data + "\t" + column2Data);
				}
				wb.close();
	}

}
