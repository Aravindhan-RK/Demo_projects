package Test_NG;

import org.testng.Assert;
import org.testng.annotations.Test;

public class SampleTNG {

	@Test(priority = 2)
	public void testlogin() {
		boolean expacted = true;
		//to check the expacted result with actual result
		Assert.assertEquals(expacted,true);
	}
	@Test(priority = 1)
	public void Registertest() {
		//this test Will Always pass there no assesion
		System.out.println("register succesfully");
	}
	@Test(priority = 3)
	public void testHomepage() {
		System.out.println("Hompepage test");
	}
}
