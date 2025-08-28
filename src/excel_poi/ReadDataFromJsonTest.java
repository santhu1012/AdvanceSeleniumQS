package excel_poi;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

public class ReadDataFromJsonTest {

	public static void main(String[] args) throws Throwable 
	{
		// TODO Auto-generated method stub
		
		JSONParser parser = new JSONParser();
		Object obj = parser.parse("C:\\Users\\user\\Desktop\\data\\appCommonData.json");
		JSONObject map = (JSONObject)obj;
		
		System.out.println(map.get("url"));
		System.out.println(map.get("browser"));
		System.out.println(map.get("username"));
		System.out.println(map.get("password"));
		System.out.println(map.get("timeout"));



	}

}
