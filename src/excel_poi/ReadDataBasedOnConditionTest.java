package excel_poi;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ReadDataBasedOnConditionTest {

	public static void main(String[] args) throws Throwable {
		// TODO Auto-generated method stub
		
		String expectedTestId = "tc_100";
		String data1 ="";
		String data2 ="";
		String data3 = "";
		boolean flag = false;
		
		//Step 1:get the excel path location &  java object of the physical excelfile
		FileInputStream fis = new FileInputStream("C:\\Users\\user\\Desktop\\data\\testscriptdata.xlsx");
		
		//Step 2:open the workbook in read mode
		Workbook wb = WorkbookFactory.create(fis);
		
		//Step 3: get the Control of the "org" sheet 
		Sheet sh = wb.getSheet("sheet2");
		
		int rowcount = sh.getLastRowNum();
		
		for(int i=0;i<=rowcount;i++)
		{
			String data = "";
			try
			{
				data = sh.getRow(i).getCell(0).toString();
				if(data.equals(expectedTestId))
				{
					flag = true;
					data1 = sh.getRow(i).getCell(i).toString();
					data2 = sh.getRow(i).getCell(i).toString();
					data3 = sh.getRow(i).getCell(i).toString();
				}
			}
			catch(Exception e)
			{
				
			}
		}
		
		if(flag==true)
		{
			System.out.println(data1);
			System.out.println(data2);
			System.out.println(data3);
		}
		else
		{
			System.out.println(expectedTestId + "data is not available");
		}

	}

}
