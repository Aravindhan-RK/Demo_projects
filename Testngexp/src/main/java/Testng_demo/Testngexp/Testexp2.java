package Testng_demo.Testngexp;

import org.testng.annotations.Test;

public class Testexp2 {
	@Test
	public void add() {
		int a=100;
		int b=150;
		int c=a+b;
		System.out.println("addition :"+c);
	}
}
