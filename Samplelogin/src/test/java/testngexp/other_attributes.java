package testngexp;

import org.junit.BeforeClass;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class other_attributes {
	public class Attributes {
		
		//@BeforeSuite:This will run before the test suite starts
		@BeforeSuite
		public void setupsuite()
		{
			System.out.println("setup test environment");
		}
		// @BeforeTest:Runs before any test case in the test tag in testNG.xml
	    @BeforeTest
	    public void Test3()
	    {
	    	System.out.println("Testng xml");
	    }
	    
		//@Beforeclass:This will run once before any methods in class
		@BeforeClass
		public void setupclass()
		{
			System.out.println("setup resource of class");
		}
		
		//@Beforemethod:This will run before each test method
		@BeforeMethod
		public void setupmethod()
		{
			System.out.println("setup before each test method");
		}
		
		//@Test:The test method that will be executed by TestNG
		@Test
		public void testmethod1()
		{
			System.out.println("Running testmethod1");
		}
		
		//@Test(priority=1):To control the execution order
		@Test(priority=1)
		public void testmethod2()
		{
			System.out.println("Running testmethod2 with priority1");
		}

		//@Test(enabled=False):This test is disabled and will not run
		@Test(enabled=false)
		public void disabledtest()
		{
			System.out.println("This method will not run");
		}
		
		//@Aftermethod:This will run after each test method
		@AfterMethod
		public void testdownmethod()
		{
			System.out.println("cleanup after each method");
		}
		
		//@Afterclass:This will run once after all methods in the class have been executed
	    @AfterClass
	    public void teardownmethod()
	    {
		   System.out.println("cleanup resource after the class");
	    }
	    //@AfterSuite:This will run once after the test suite completes
	    @AfterSuite
	    public void teardownsuite()
	    {
	    	System.out.println("cleanup after the entire  suite");
	    }
	   
	    //@Aftertest:Runs after the all test case in the test tag
	    @AfterTest
	    public void Test5()
	    {
	    	System.out.println("After tag");
	    }
	}
}

