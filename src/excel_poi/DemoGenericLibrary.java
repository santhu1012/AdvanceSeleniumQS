package excel_poi;

import java.io.IOException;

public class DemoGenericLibrary 
{

	public static void main(String[] args) throws IOException 
	{
		// TODO Auto-generated method stub
		
		FileLib f = new FileLib();
		
		String url = f.getPropertyData("url");
		String un = f.getPropertyData("username");
		String pwd = f.getPropertyData("password");
				
				System.out.println(url);
		System.out.println(un);
		System.out.println(pwd);
		
		f.setExcelData("CreateCustomer", 1, 4, "skipped");
		System.out.println(f.getExcelData("CreateCustomer", 1, 4));
		
		
		
		
		
		
		

	}

}
