package testngexp;

import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

public class Aftersuite1 {
	@BeforeSuite
	public void setupsuite()
	{
		System.out.println("setup test environment");
	}
	@Test
	public void sum() {
		System.out.println(20+50);
	}
	@AfterSuite
    public void teardownsuite()
    {
    	System.out.println("cleanup after the entire  suite");
    }
}
