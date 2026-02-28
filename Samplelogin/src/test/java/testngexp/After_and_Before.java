package testngexp;

import org.junit.After;
import org.junit.Before;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class After_and_Before {
@BeforeMethod
public void sum() {
	System.out.println("A+B="+(23+45));	
}
@Test
public void sub() {
	System.out.println("Test");	
}
@AfterMethod
public void multi() {
	System.out.println("AxB="+(2*4));	
}
}
