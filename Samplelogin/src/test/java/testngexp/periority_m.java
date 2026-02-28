package testngexp;

import org.testng.annotations.Test;

public class periority_m {
@Test(priority=1)
public void name1() {
	System.out.println("1.Name:ram");
} 
@Test(priority=-1)
public void name2() {
	System.out.println("2.Name:mohan");
}
@Test(priority=-2)
public void name3() {
	System.out.println("3.Name:hari");
}
@Test(priority=0)
public void name4() {
	System.out.println("4.Name:sam");
}
}
