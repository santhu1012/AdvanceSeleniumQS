package com.qs.assignment;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class DemoWebShop {

	public static void main(String[] args) throws Throwable 
	{
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		driver.findElement(By.xpath("//a[text()='14.1-inch Laptop']/../..//input[@value='Add to cart']")).click();
		
		driver.findElement(By.xpath("//a[contains(text(),'Books')]")).click();
		
		driver.findElement(By.xpath("//a[text()='Computing and Internet']/../../..//input")).click();
		
		driver.findElement(By.xpath("//a[text()='Health Book']../../..//input")).click();
		
		
		driver.findElement(By.xpath("//li[@id='topcartlink']//a[@href='/cart' and @class='ico-cart']")).click();
		
		WebElement screen=	driver.findElement(By.xpath("//div[@class='master-wrapper-content']"));
		File scr = screen.getScreenshotAs(OutputType.FILE);
		File destinationFile = new File("screenshots/example_screenshot.png");
		
		FileHandler.copy(scr, destinationFile);
		
		

	}

}
