package com.qs.assignment;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CreateProject {

	public static void main(String[] args) 
	{
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

		driver.get("http://49.249.28.218:8091/");
		driver.findElement(By.id("username")).sendKeys("rmgyantra");
		driver.findElement(By.id("inputPassword")).sendKeys("rmgy@9999");
		driver.findElement(By.xpath("//div//button[@class='btn btn-primary btn-lg btn-block' and @type='submit']")).click();
		driver.findElement(By.xpath("//div//ul/li//a[text()='Projects']")).click();
		driver.findElement(By.xpath("//div//button//span[contains(text(),'Create Project')]")).click();
		
		
		driver.close();
		

	}

}
