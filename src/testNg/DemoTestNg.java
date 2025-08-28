package testNg;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class DemoTestNg
{
	@Test
	public void testDemo()
	{
		Reporter.log("welcome",true);
		System.out.println("hi");
		
		Reporter.log("bye",true);
		Reporter.log("welcome",false);
		Reporter.log("hello");
	}

}
