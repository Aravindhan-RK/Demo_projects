package Test_NG;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class After_Before_Method {
	@BeforeMethod //Excutes before each @Test
	public void TestbeforeMethod(){
		System.out.println("BeforeMethod");
	}
	@Test(groups="smoke")
	public void Test1() {
		System.out.println("Test1");
	}
	@Test(groups="regression")
	public void Test2() {
		System.out.println("Test2");
	}
	@Test(groups="smoke")
	public void Test3() {
		System.out.println("Test3");
	}
	@Test(groups="regression")
	public void Test4() {
		System.out.println("Test4");
	}
	@Test(groups="regression")
	public void Test5() {
		System.out.println("Test5");
	}
	@AfterMethod //Excutes After each @Test
	public void testAfterMethod() {
		System.out.println("After Test Method");
	}
}
