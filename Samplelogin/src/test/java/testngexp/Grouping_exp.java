package testngexp;

import org.testng.annotations.Test;

public class Grouping_exp {
@Test(groups="group1")
public void name1() {
String name="hari";
int age=10;
System.out.println("Name:"+name);
System.out.println("Age:"+age);

}
@Test(groups = "group2")
public void name2() {
	String name="ram";
	int age=30;
	System.out.println("Name:"+name);
	System.out.println("Age:"+age);

}
@Test(groups="group2")
public void name3(){
	String name="gopi";
	int age=20;
	System.out.println("Name:"+name);
	System.out.println("Age:"+age);
	
}
}
