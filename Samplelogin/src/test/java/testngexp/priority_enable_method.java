package testngexp;

import org.testng.annotations.Test;

public class priority_enable_method {
@Test(priority=1)
public void test() {
	System.out.println("Test:1");
}
@Test(priority=2,enabled=false)
public void test1() {
	System.out.println("Test:2");
}
@Test(priority=0)
public void test2() {
	System.out.println("Test:3");
}
}
