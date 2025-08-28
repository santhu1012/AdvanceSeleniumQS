package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DemoCssSelector {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.get("‪C:\\Users\\user\\Desktop\\demo.html");
		
		driver.findElement(By.cssSelector("a[id='d1]")).click();
		driver.navigate().back();
		
		driver.findElement(By.cssSelector("a[name='n1]")).click();
		driver.navigate().back();
		
		driver.findElement(By.cssSelector("a[class='c1]")).click();
		driver.navigate().back();
		
		driver.findElement(By.cssSelector("a[href='https://www.jspiders.com']")).click();
		driver.navigate().back();
		
		
		
	}

}
