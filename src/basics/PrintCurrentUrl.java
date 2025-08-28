package basics;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class PrintCurrentUrl 
{

	public static void main(String[] args)
	{
		// TODO Auto-generated method stub
		
		WebDriver  driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.seleniumhq.org/");
		
		String url = driver.getCurrentUrl();
		
		if(url.equals("https://www.selenium.dev/"))
		{
			System.out.println("url is successfully navigating and pass");
		}
		else
		{
			System.out.println("url is not succesfully and fail");
		}
		driver.close();
	}

}
