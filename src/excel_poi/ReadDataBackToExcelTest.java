package excel_poi;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ReadDataBackToExcelTest {

	public static void main(String[] args) throws Throwable {
		// TODO Auto-generated method stub
		
		//Step 1:get the excel path location &  java object of the physical excelfile
				FileInputStream fis = new FileInputStream("C:\\Users\\user\\Desktop\\data\\testscriptdata.xlsx");
				
				//Step 2:open the workbook in read mode
				Workbook wb = WorkbookFactory.create(fis);
				
				//Step 3: get the Control of the "org" sheet 
				Sheet sh = wb.getSheet("sheet2");
				
				Row row = sh.getRow(1);
				Cell cell = row.createCell(4);
				cell.setCellType(CellType.STRING);
				cell.setCellValue("FAIL");
				
				FileOutputStream fos = new FileOutputStream("C:\\Users\\user\\Desktop\\data\\testscriptdata.xlsx");
				wb.write(fos);
				wb.close();
				System.out.println("----Executed------");
	}

}
