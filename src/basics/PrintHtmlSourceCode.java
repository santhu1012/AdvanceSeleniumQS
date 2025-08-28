package basics;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class PrintHtmlSourceCode {

	public static void main(String[] args) 
	{
		// TODO Auto-generated method stub
		
		WebDriver  driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.google.com/");
		
		String htmlcode = driver.getPageSource();
		System.out.println(htmlcode);
		
		driver.close();
	}

}
