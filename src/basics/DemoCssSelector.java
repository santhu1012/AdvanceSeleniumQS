package basics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DemoCssSelector 
{

	public static void main(String[] args) throws InterruptedException 
	{
		// TODO Auto-generated method stub


		WebDriver driver = new ChromeDriver();
		driver.get("C:\\Users\\user\\Desktop\\demo.html");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		
		driver.findElement(By.cssSelector("a[id='d1']")).click();
		driver.navigate().back();
		Thread.sleep(1000);
		
		driver.findElement(By.cssSelector("a[name='n1']")).click();
		driver.navigate().back();
		Thread.sleep(1000);
		
		driver.findElement(By.cssSelector("a[class='c1']")).click();
		driver.navigate().back();
		Thread.sleep(1000);
		
		driver.findElement(By.cssSelector("a[href='https://www.jspiders.com']")).click();
		driver.navigate().back();
		Thread.sleep(1000);
		
		driver.close();
	}

}
