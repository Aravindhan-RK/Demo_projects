package testngexp;

import org.testng.annotations.Test;

public class grouping_exp2 {
	@Test(groups="group1")
public void email1() {
	System.out.println("hari234@gmail");
}
	@Test(groups="group2")
public void email2() {
	System.out.println("ram234@gmail");
}
@Test(groups="group2")
public void email3() {
	System.out.println("gopi234@gmail");
}
}
