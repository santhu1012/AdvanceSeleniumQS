package com.qs.assignment;

import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DemoQspiders {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/ui/browser/multipleWindow?sublist=2");
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		String parent_window = driver.getWindowHandle();
		
		
		driver.findElement(By.xpath("//div/button[contains(text(),'Shop Now')]")).click();
		
		Set<String> allwindows_handles = driver.getWindowHandles();
		Iterator it = allwindows_handles.iterator();
		for(String handle:allwindows_handles)
		{
			driver.switchTo().window(handle);
			if(!parent_window.equals(allwindows_handles))
			{
				driver.close();
			}
			
		}
		
		
	}

}
