package Test_NG;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Before_and_Afterclass {
	@BeforeClass//Executes once before all methods
	public void testBefore() {
		System.out.println("TestBefore class");
	}
	@BeforeMethod //Excutes before each @Test
	public void TestbeforeMethod(){
		System.out.println("BeforeMethod");
	}
	@Test
	public void Test1() {
		System.out.println("Test1");
	}
	@Test
	public void Test2() {
		System.out.println("Test2");
	}
	@Test
	public void Test3() {
		System.out.println("Test3");
	}
	@AfterMethod //Excutes After each @Test
	public void testAfterMethod() {
		System.out.println("After Test Method");
	}
	@AfterClass //Executes once last after all methods
	public void testAfter() {
		System.out.println("Test After class");
	}
	
}
