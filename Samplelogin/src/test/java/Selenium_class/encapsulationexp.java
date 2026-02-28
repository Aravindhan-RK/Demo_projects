package Selenium_class;


public class encapsulationexp {
	private String name;
	
	public String getname() {
		return name;
	}
	public void setname(String name) {
		this.name = name;
	} 

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		encapsulationexp ob = new encapsulationexp();
		ob.setname("mohan");
		System.out.println("Name:"+ob.getname());
		
	}
}
