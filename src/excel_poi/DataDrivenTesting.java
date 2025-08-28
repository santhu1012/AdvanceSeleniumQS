package excel_poi;

import java.util.ArrayList;
import java.util.HashMap;

public class DataDrivenTesting 
{

	public static void main(String[] args) 
	{
		// TODO Auto-generated method stub
		
		ArrayList<String> al = new ArrayList();
		al.add("admin");
		al.add("admin@actitime.com");
		al.add("manager");
		System.out.println(al.get(0));
		
		HashMap<String,String> hm = new HashMap<>();
		hm.put("url", "https://demo.actitime.com");
		hm.put("username","admin");
		hm.put("email", "admin@actitime.com");
		hm.put("password", "manager");
		System.out.println(hm.get("password"));

	}

}
